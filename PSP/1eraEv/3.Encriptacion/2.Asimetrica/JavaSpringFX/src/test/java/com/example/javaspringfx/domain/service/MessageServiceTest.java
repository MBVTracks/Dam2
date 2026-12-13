package com.example.javaspringfx.domain.service;

import com.example.javaspringfx.common.seguridad.simetrico.AesTestIVRandomMAC;
import com.example.javaspringfx.dao.imp.DaoMessage;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.validators.GroupValidator;
import com.example.javaspringfx.domain.validators.UserValidator;
import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.security.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {
    @Mock
    DaoMessage daoMessage;
    @Mock
    UserValidator userValidator;
    @Mock
    GroupValidator groupValidator;
    @Mock
    AesTestIVRandomMAC aesTestIVRandomMAC;

    @InjectMocks
    MessageService messageService;

    @Test
    void createMessageRight() {
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());

        when(userValidator.validateUser(message.getUser())).thenReturn(Either.right(true));
        when(groupValidator.validateGrupo(message.getGroup())).thenReturn(Either.right(true));
        when(aesTestIVRandomMAC.encrypt(anyString())).thenReturn("encryptedText");
        when(daoMessage.createMessage(any())).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Boolean> result = messageService.createMessage(message);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).isTrue();
    }

    @Test
    void createMessageLeft(){
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());

        when(userValidator.validateUser(message.getUser())).thenReturn(Either.left(new ErrorAppDatesNoValid("User not found.")));

        //When
        Either<ErrorApp, Boolean> result = messageService.createMessage(message);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getMessagesRight() {
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());

        when(userValidator.validateUser(message.getUser())).thenReturn(Either.right(true));
        when(daoMessage.getMessages(anyString())).thenReturn(Either.right(List.of(message)));
        when(aesTestIVRandomMAC.decrypt(anyString())).thenReturn("decryptedText");

        //When
        Either<ErrorApp, List<Message>> result = messageService.getMessages(message.getText(), message.getUser());

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void getMessageLeft(){
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());

        when(userValidator.validateUser(message.getUser())).thenReturn(Either.right(true));
        when(daoMessage.getMessages(anyString())).thenReturn(Either.left(new ErrorAppDatesNoValid("Error.")));

        //When
        Either<ErrorApp, List<Message>> result = messageService.getMessages(message.getText(), message.getUser());

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}