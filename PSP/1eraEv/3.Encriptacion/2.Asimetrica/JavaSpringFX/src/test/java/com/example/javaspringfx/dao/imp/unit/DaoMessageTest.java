package com.example.javaspringfx.dao.imp.unit;

import com.example.javaspringfx.dao.imp.DaoDB;
import com.example.javaspringfx.dao.imp.DaoGroup;
import com.example.javaspringfx.dao.imp.DaoMessage;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class DaoMessageTest {

    @Mock
    DaoDB daoDB;
    @Mock
    DaoGroup daoGroup;

    @InjectMocks
    DaoMessage daoMessage;

    @Test
    void createMessageRight() {
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());
        List<Message> messageList = new ArrayList<>();
        messageList.add(message);

        when(daoDB.loadMessages()).thenReturn(Either.right(messageList));
        when(daoDB.saveMessages(messageList)).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Boolean> result = daoMessage.createMessage(message);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).isTrue();
    }

    @Test
    void createMessageLeft(){
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());

        when(daoDB.loadMessages()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error.")));

        //When
        Either<ErrorApp, Boolean> result = daoMessage.createMessage(message);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getMessagesRight() {
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());
        List<Message> messageList = new ArrayList<>();
        messageList.add(message);

        when(daoGroup.getGroupByName(message.getGroup().getName())).thenReturn(Either.right(message.getGroup()));
        when(daoDB.loadMessages()).thenReturn(Either.right(messageList));

        //When
        Either<ErrorApp, List<Message>> result = daoMessage.getMessages(message.getGroup().getName());

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void getMessagesLeft(){
        //Given
        Message message = new Message("Hi", new User("L", "psp"), new Group("Ls", "listos", new User("K", "kk"), new ArrayList<>(), true), LocalDateTime.now());

        when(daoGroup.getGroupByName(message.getGroup().getName())).thenReturn(Either.right(message.getGroup()));
        when(daoDB.loadMessages()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error.")));

        //When
        Either<ErrorApp, List<Message>> result = daoMessage.getMessages(message.getGroup().getName());

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}