package com.example.javaspringfx.common.seguridad.simetrico;

import com.example.javaspringfx.common.utils.Constants;
import com.google.common.primitives.Bytes;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Base64;

@Getter
@Log4j2
@Component
public class AesTestIVRandomMAC {
    @Value("${secretKey}")
    private String secretKeyAES;

    public String encrypt(String strToEncrypt){
        return encrypt(strToEncrypt, secretKeyAES);
    }

    public String encrypt(String strToEncrypt, String secretKeyAES){
        return encryptAES(strToEncrypt, secretKeyAES);
    }

    public String decrypt(String strToEncrypt){
        return decrypt(strToEncrypt, secretKeyAES);
    }

    public String decrypt(String strToEncrypt, String secretKeyAES){
        return decryptAES(strToEncrypt, secretKeyAES);
    }

    private String encryptAES(String strToEncrypt, String secretKeyAES) {
        try {
            byte [] iv = new byte[12];
            byte []salt = new byte[16];
            SecureRandom sr = new SecureRandom();
            sr.nextBytes(iv);
            sr.nextBytes(salt);
            GCMParameterSpec parameterSpec;
            parameterSpec = new GCMParameterSpec(128, iv);


            SecretKeyFactory factory = SecretKeyFactory.getInstance(Constants.SECRET_KEY_FACTORY_ALGO);
            // En JDK8 esta limitado a 128 bits, desde el 9 puede ser de 256.
            KeySpec spec = new PBEKeySpec(secretKeyAES.toCharArray(), salt, 65536, 256);
            SecretKey tmp = factory.generateSecret(spec);
            SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), Constants.SECRET_KEY_SPEC_ALGO);

            Cipher cipher = Cipher.getInstance(Constants.CIPHER_TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, parameterSpec);
            return Base64.getUrlEncoder().encodeToString(Bytes.concat(iv,salt,
                    cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8))));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public String decryptAES(String strToDecrypt, String secretKeyAES) {
        try {
            byte[] decoded = Base64.getUrlDecoder().decode(strToDecrypt);
            byte[] iv = Arrays.copyOf(decoded, 12);
            byte []salt = Arrays.copyOfRange(decoded, 12,28);

            GCMParameterSpec parameterSpec = new GCMParameterSpec(128, iv);

            SecretKeyFactory factory;
            factory = SecretKeyFactory.getInstance(Constants.SECRET_KEY_FACTORY_ALGO);
            KeySpec spec = new PBEKeySpec(secretKeyAES.toCharArray(), salt, 65536,256);
            SecretKey tmp = factory.generateSecret(spec);
            SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), Constants.SECRET_KEY_SPEC_ALGO);

            Cipher cipher = Cipher.getInstance(Constants.CIPHER_TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, parameterSpec);
            return new String(cipher.doFinal(Arrays.copyOfRange(decoded, 28, decoded.length)), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }
}
