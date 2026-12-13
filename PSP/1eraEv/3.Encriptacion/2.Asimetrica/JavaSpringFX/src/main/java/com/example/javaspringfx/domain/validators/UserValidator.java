package com.example.javaspringfx.domain.validators;

import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {
    public Either<ErrorApp,Boolean> validateUser(User user){
        if (user.getName().isBlank() || user.getName().isEmpty()) {
            return Either.left(new ErrorAppDatesNoValid("nombre no valido."));
        }
        return Either.right(true);
    }
    public Either<ErrorApp,Boolean> validatePassword(User user){
        if (user.getPassword().isBlank() || user.getPassword().isEmpty()) {
            return Either.left(new ErrorAppDatesNoValid("password incorrecta."));
        }
        return Either.right(true);
    }
}
