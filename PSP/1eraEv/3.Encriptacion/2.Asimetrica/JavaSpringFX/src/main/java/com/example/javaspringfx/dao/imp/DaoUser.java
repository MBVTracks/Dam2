package com.example.javaspringfx.dao.imp;

import com.example.javaspringfx.common.seguridad.asimetrico.GenerateKeys;
import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import lombok.Getter;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.springframework.stereotype.Repository;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;

import java.util.Date;
import java.util.List;

@Getter
@Repository
public class DaoUser {
    private final DaoDB db;
    private final GenerateKeys generateKeys;

    public DaoUser(DaoDB db, GenerateKeys generateKeys) {
        this.db = db;
        this.generateKeys = generateKeys;
    }

    public Either<ErrorApp, Boolean> register(User user, String pass){
        Either<ErrorApp, List<User>> result = db.loadUsers();

        return result
                .flatMap(u -> {
                    if (u.stream().anyMatch(user1 -> user1.getName().equals(user.getName())))
                        return Either.left(new ErrorAppDatesNoValid(Constants.USUARIO_REGISTRO_ERROR));

                    generateKeys.generateUserKeys(user, pass);

                    int maxId = u.stream()
                    .mapToInt(User::getId)
                    .max()
                    .orElse(0);
                    user.setId(maxId + 1);
                    u.add(user);

                    return db.saveUsers(u);
                });
    }

    public Either<ErrorApp, User> getUserByName(String name){
        Either<ErrorApp, List<User>> result = db.loadUsers();

        return result.flatMap(u -> {
            User nameUser = u.stream()
                    .filter(user -> user.getName().equals(name))
                    .findFirst()
                    .orElse(null);
            if (nameUser != null)
                return Either.right(nameUser);
            else
                return Either.left(new ErrorAppDatesNoValid(Constants.USER_NOT_FOUND));
        });
    }
}


