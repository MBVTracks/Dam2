package com.example.javaspringfx.dao.imp;

import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import lombok.Getter;
import org.springframework.stereotype.Repository;
import java.util.List;

@Getter
@Repository
public class DaoUser {
    private final DaoDB db;

    public DaoUser(DaoDB db) {
        this.db = db;
    }

    public Either<ErrorApp, Boolean> register(User user){
        Either<ErrorApp, List<User>> result = db.loadUsers();

        return result
                .flatMap(u -> {
                    if (u.stream().anyMatch(user1 -> user1.getName().equals(user.getName())))
                        return Either.left(new ErrorAppDatesNoValid(Constants.USUARIO_REGISTRO_ERROR));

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


