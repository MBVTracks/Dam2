package com.example.javaspringfx.common.seguridad.asimetrico;

import com.google.common.primitives.Bytes;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;


@Getter
@Log4j2
@Component
public class CifradoRSA {

    public String encryptRSA(String strToEncrypt, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            return Base64.getUrlEncoder().encodeToString(Bytes.concat(
                    cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8))));

        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public String decryptRSA(String strToDecrypt, PrivateKey privateKey) {
        try {
            byte[] decoded = Base64.getUrlDecoder().decode(strToDecrypt);
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
            return new String(cipher.doFinal(decoded), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }
}
