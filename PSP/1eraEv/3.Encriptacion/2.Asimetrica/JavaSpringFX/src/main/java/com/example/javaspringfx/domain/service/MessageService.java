package com.example.javaspringfx.domain.service;

import com.example.javaspringfx.common.seguridad.asimetrico.CifradoRSA;
import com.example.javaspringfx.common.seguridad.asimetrico.GenerateKeys;
import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.common.seguridad.simetrico.AesTestIVRandomMAC;
import com.example.javaspringfx.dao.imp.DaoMessage;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.validators.GroupValidator;
import com.example.javaspringfx.domain.validators.UserValidator;
import io.vavr.control.Either;
import lombok.extern.log4j.Log4j2;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.Base64;
import org.springframework.stereotype.Service;
import java.security.Signature;
import java.security.SecureRandom;
import java.util.List;

@Log4j2
@Service
public class MessageService {
    private final DaoMessage daoMessage;
    private final UserValidator userValidator;
    private final GroupValidator groupValidator;
    private final AesTestIVRandomMAC aesTestIVRandomMAC;
    private final CifradoRSA cifrarRSA;
    private final GenerateKeys generateKeys;

    public MessageService(DaoMessage daoMessage, UserValidator userValidator, GroupValidator groupValidator, AesTestIVRandomMAC aesTestIVRandomMAC, CifradoRSA cifrarRSA, GenerateKeys generateKeys) {
        this.daoMessage = daoMessage;
        this.userValidator = userValidator;
        this.groupValidator = groupValidator;
        this.aesTestIVRandomMAC = aesTestIVRandomMAC;
        this.cifrarRSA = cifrarRSA;
        this.generateKeys = generateKeys;
    }

    private String generateRandomKey(){
        byte [] simetricRandomKey = new byte[32];
        SecureRandom sr = new SecureRandom();
        sr.nextBytes(simetricRandomKey);

        return Base64.getUrlEncoder().encodeToString(simetricRandomKey);
    }

    public Either<ErrorApp, Boolean> createMessage(Message message) {
        if (userValidator.validateUser(message.getUser()).isRight() && groupValidator.validateGrupo(message.getGroup()).isRight()){
            String simKey = generateRandomKey();
            String encrypt;

            if (!message.getGroup().isPublic()){
                encrypt = aesTestIVRandomMAC.encrypt(message.getText(), simKey);

                try{

                    for (User user: message.getGroup().getUsers()){
                        String alias = user.getName();
                        Certificate certificate = generateKeys.getKeyStore().getCertificate(alias);

                        if (certificate != null){
                            PublicKey publicKey = certificate.getPublicKey();
                            String encryptRSA = cifrarRSA.encryptRSA(simKey, publicKey);
                            message.getKeys().put(user.getName(), encryptRSA);
                        }
                    }

                    String emisor = message.getUser().getName();

                    KeyStore.ProtectionParameter entryPassword = new KeyStore.PasswordProtection(message.getUser().getKeyStorePassword().toCharArray());
                    KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) generateKeys.getKeyStore().getEntry(emisor, entryPassword);

                    PrivateKey privateKey = privateKeyEntry.getPrivateKey();

                    Signature sign = Signature.getInstance("SHA256WithRSA");
                    sign.initSign(privateKey);
                    sign.update(encrypt.getBytes(StandardCharsets.UTF_8));
                    byte[] signBytes = sign.sign();

                    String signBase64 = Base64.getEncoder().encodeToString(signBytes);
                    message.setSign(signBase64);

                } catch (Exception e){
                    e.printStackTrace();
                }
            } else {
                encrypt = aesTestIVRandomMAC.encrypt(message.getText());
            }
            message.setText(encrypt);
            return daoMessage.createMessage(message);
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.MESSAGE_SEND_ERROR));
    }

    public Either<ErrorApp, List<Message>> getMessages(String name, User user){
        if (userValidator.validateUser(user).isRight()){

            return daoMessage.getMessages(name)
                    .map(messages -> messages.stream()
                            .peek(message -> {
                                if (!message.getGroup().isPublic()){
                                    try {
                                        FileInputStream fis = new FileInputStream("keystore.jks");
                                        KeyStore keyStore = KeyStore.getInstance("JKS");
                                        char[] password = "password".toCharArray();
                                        keyStore.load(fis, password);

                                        String alias = user.getName();
                                        KeyStore.ProtectionParameter entryPassword = new KeyStore.PasswordProtection(user.getKeyStorePassword().toCharArray());
                                        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStore.getEntry(alias, entryPassword);

                                        String encryptedText = message.getText();

                                        if (privateKeyEntry != null) {
                                            PrivateKey privateKey = privateKeyEntry.getPrivateKey();

                                            String simKey = message.getKeys().get(user.getName());
                                            String decryptRSA = cifrarRSA.decryptRSA(simKey, privateKey);
                                            String decryptText = aesTestIVRandomMAC.decrypt(message.getText(), decryptRSA);

                                            message.setText(decryptText);

                                            String emisor = message.getUser().getName();
                                            Certificate certificate = keyStore.getCertificate(emisor);

                                            if (certificate != null){
                                                PublicKey publicKey = certificate.getPublicKey();
                                                Signature sign = Signature.getInstance("SHA256WithRSA");
                                                sign.initVerify(publicKey);
                                                sign.update(encryptedText.getBytes(StandardCharsets.UTF_8));
                                                boolean valid = sign.verify(Base64.getDecoder().decode(message.getSign()));
                                                if (!valid)
                                                    message.setVerified(false);
                                                else
                                                    message.setVerified(true);
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    String decrypt = aesTestIVRandomMAC.decrypt(message.getText());
                                    message.setText(decrypt);
                                }
                            }).toList());
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.MESSAGE_NOT_FOUND));
    }
}
