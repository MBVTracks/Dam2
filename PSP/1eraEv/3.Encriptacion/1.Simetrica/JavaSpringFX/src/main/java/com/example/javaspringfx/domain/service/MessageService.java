package com.example.javaspringfx.domain.service;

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
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
public class MessageService {
    private final DaoMessage daoMessage;
    private final UserValidator userValidator;
    private final GroupValidator groupValidator;
    private final AesTestIVRandomMAC aesTestIVRandomMAC;

    public MessageService(DaoMessage daoMessage, UserValidator userValidator, GroupValidator groupValidator, AesTestIVRandomMAC aesTestIVRandomMAC) {
        this.daoMessage = daoMessage;
        this.userValidator = userValidator;
        this.groupValidator = groupValidator;
        this.aesTestIVRandomMAC = aesTestIVRandomMAC;
    }

    public Either<ErrorApp, Boolean> createMessage(Message message) {
        if (userValidator.validateUser(message.getUser()).isRight() && groupValidator.validateGrupo(message.getGroup()).isRight()){
            String encrypt = aesTestIVRandomMAC.encrypt(message.getText());
            message.setText(encrypt);
            return daoMessage.createMessage(message);
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.MESSAGE_SEND_ERROR));
    }
    public Either<ErrorApp, List<Message>> getMessages(String name, User user){
        if (userValidator.validateUser(user).isRight()){

            return daoMessage.getMessages(name)
                    .map(messages -> messages.stream()
                            .map(message -> {
                                String decrypt = aesTestIVRandomMAC.decrypt(message.getText());
                                message.setText(decrypt);
                                return message;
                            }).toList());
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.MESSAGE_NOT_FOUND));
    }
}
