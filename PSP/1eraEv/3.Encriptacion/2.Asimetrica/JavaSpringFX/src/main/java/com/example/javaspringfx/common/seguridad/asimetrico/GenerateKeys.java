package com.example.javaspringfx.common.seguridad.asimetrico;

import com.example.javaspringfx.domain.model.User;
import lombok.Data;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.springframework.stereotype.Component;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;

@Data
@Component
public class GenerateKeys {

    private KeyStore keyStore;
    private char[] password;

    public void generateUserKeys(User user, String pass) {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();

            generateKeyStore();

            String alias = user.getName();
            KeyStore.ProtectionParameter entryPassword = new KeyStore.PasswordProtection(password);
            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStore.getEntry(alias, entryPassword);

            PrivateKey privateKey = privateKeyEntry.getPrivateKey();

            X509Certificate certificate = generateSelfSignedCertificate(keyPair, privateKey);

            keyStore.setKeyEntry(user.getName(), keyPair.getPrivate(), pass.toCharArray(), new Certificate[]{certificate});

            try (FileOutputStream fos = new FileOutputStream("keystore.jks")) {
                keyStore.store(fos, password);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public void generateKeyStore() throws Exception {
        try(FileInputStream fis = new FileInputStream("keystore.jks")){
            keyStore = KeyStore.getInstance("JKS");
            String passwordKey = "password"; // Contraseña para proteger el keystore
            password = passwordKey.toCharArray();
            keyStore.load(fis, password);
        }
    }

    private X509Certificate generateSelfSignedCertificate(KeyPair keyPair, PrivateKey caPrivateKey) throws Exception {
        // Configurar el DN del emisor y el sujeto
        X500Name issuer = new X500Name("CN=Test Certificate");
        X500Name subject = issuer;

        // Definir el periodo de validez del certificado
        Date notBefore = new Date(System.currentTimeMillis() - 1000L * 60 * 60 * 24); // Un día antes
        Date notAfter = new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 365); // Válido por un año

        // Número de serie único
        BigInteger serialNumber = BigInteger.valueOf(System.currentTimeMillis());

        // Crear el constructor del certificado
        SubjectPublicKeyInfo subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(keyPair.getPublic().getEncoded());
        X509v3CertificateBuilder certificateBuilder = new JcaX509v3CertificateBuilder(
                issuer, serialNumber, notBefore, notAfter, subject, subjectPublicKeyInfo
        );

        // Crear el firmante de contenido para firmar el certificado con la clave privada
        ContentSigner contentSigner = new JcaContentSignerBuilder("SHA256withRSA")
                .build(caPrivateKey);

        // Generar el certificado
        X509CertificateHolder certificateHolder = certificateBuilder.build(contentSigner);

        // Convertir el certificado de BouncyCastle a X509Certificate (clase estándar de Java)
        return new JcaX509CertificateConverter()
                .getCertificate(certificateHolder);
    }
}
