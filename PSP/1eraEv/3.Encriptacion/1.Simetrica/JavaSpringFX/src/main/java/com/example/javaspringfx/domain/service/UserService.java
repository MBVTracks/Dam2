package com.example.javaspringfx.domain.service;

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


@Log4j2
@Service
public class UserService {
    private final DaoUser daoUser;
    private final UserValidator userValidator;
    private final PasswordEncoder passwordEncoder;

    public UserService(DaoUser daoUser, UserValidator userValidator, PasswordEncoder passwordEncoder) {
        this.daoUser = daoUser;
        this.userValidator = userValidator;
        this.passwordEncoder = passwordEncoder;
    }

    public Either<ErrorApp, Boolean> register(User user){
        if (userValidator.validateUser(user).isRight() && userValidator.validatePassword(user).isRight()){
            String hashedPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(hashedPassword);
            return daoUser.register(user);
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.USUARIO_REGISTRO_ERROR));
    }
    public Either<ErrorApp, User> login(User user){
        if (userValidator.validateUser(user).isRight() && userValidator.validatePassword(user).isRight()){
            Either<ErrorApp, User> daoUserByName = daoUser.getUserByName(user.getName());

            return daoUserByName
                    .flatMap(user1 -> {
                        if (passwordEncoder.matches(user.getPassword(), user1.getPassword())) {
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
