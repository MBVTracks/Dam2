package com.example.javaspringfx.domain.service;

import com.example.javaspringfx.common.seguridad.asimetrico.GenerateKeys;
import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.dao.imp.DaoUser;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.validators.UserValidator;
import io.vavr.control.Either;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;

@Log4j2
@Service
public class UserService {
    private final DaoUser daoUser;
    private final UserValidator userValidator;
    private final PasswordEncoder passwordEncoder;
    private final GenerateKeys generateKeys;

    public UserService(DaoUser daoUser, UserValidator userValidator, PasswordEncoder passwordEncoder, GenerateKeys generateKeys) {
        this.daoUser = daoUser;
        this.userValidator = userValidator;
        this.passwordEncoder = passwordEncoder;
        this.generateKeys = generateKeys;
    }

    public Either<ErrorApp, Boolean> register(User user){
        if (userValidator.validateUser(user).isRight() && userValidator.validatePassword(user).isRight()){
            String password = user.getPassword();

            user.setKeyStorePassword(password);
            user.setPassword(passwordEncoder.encode(password));

            return daoUser.register(user, password);
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.USUARIO_REGISTRO_ERROR));
    }

    public Either<ErrorApp, User> login(User user){
        if (userValidator.validateUser(user).isRight() && userValidator.validatePassword(user).isRight()){
            Either<ErrorApp, User> daoUserByName = daoUser.getUserByName(user.getName());

            return daoUserByName
                    .flatMap(user1 -> {
                        if (passwordEncoder.matches(user.getPassword(), user1.getPassword())) {
                            try{

                                generateKeys.generateKeyStore();

                                String alias = user.getName();
                                KeyStore.ProtectionParameter entryPassword = new KeyStore.PasswordProtection(user.getPassword().toCharArray());
                                KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) generateKeys.getKeyStore().getEntry(alias, entryPassword);

                                if (privateKeyEntry != null){
                                    PrivateKey privateKey = privateKeyEntry.getPrivateKey();
                                    Certificate certificate = generateKeys.getKeyStore().getCertificate(alias);
                                    PublicKey publicKey = certificate.getPublicKey();
                                }
                            } catch (Exception e){
                                e.printStackTrace();
                            }
                            return Either.right(user1);
                        } else
                            return Either.left(new ErrorAppDatesNoValid(Constants.USER_NOT_FOUND));
                    });
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.LOGIN_ERROR));
    }

    public Either<ErrorApp, User> getUserByName(String name){
        if (!(name.isEmpty() || name.isBlank()))
            return daoUser.getUserByName(name);
        else
            return Either.left(new ErrorAppDatesNoValid(Constants.USER_NOT_FOUND));
    }
}
