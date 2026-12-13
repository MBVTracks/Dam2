package com.example.javaspringfx.domain.validators;

import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import io.vavr.control.Either;
import org.springframework.stereotype.Component;

@Component
public class GroupValidator {
    public Either<ErrorApp,Boolean> validateGrupo(Group group){
        boolean ok = true;

        if (group.getName().isBlank() || group.getName().isEmpty()) {
            return Either.left(new ErrorAppDatesNoValid("nombre no valido."));
        }
        else if (group.getPassword().isBlank() || group.getPassword().isEmpty()) {
            return Either.left(new ErrorAppDatesNoValid("password incorrecta."));
        }
        return Either.right(true);
    }
}
