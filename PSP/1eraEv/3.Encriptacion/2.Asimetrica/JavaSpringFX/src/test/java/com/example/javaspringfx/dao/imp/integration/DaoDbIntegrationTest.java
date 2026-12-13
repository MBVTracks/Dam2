package com.example.javaspringfx.dao.imp.integration;

import com.example.javaspringfx.dao.imp.DaoDB;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@Log4j2
@SpringBootTest
@ActiveProfiles("test")
class DaoDbIntegrationTest {

    @Autowired
    DaoDB daoDB;

    @BeforeEach
    void setUp() {
        try (FileWriter w = new FileWriter(daoDB.getConfiguration().getPathJsonMessages())){
            w.write("[]");
        } catch (IOException e) {
            log.error(e.getMessage());
        }
    }

    @Test
    void loadMessages_success() {
        //Given
        //When
        Either<ErrorApp, List<Message>> result = daoDB.loadMessages();

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void loadMessages_fail_fileNotFound(){
        //Given
        try {
            Files.delete(Paths.get("src/test/resources/data/messages-test.json"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //When
        Either<ErrorApp, List<Message>> result = daoDB.loadMessages();

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void saveMessages_success() {
        //Given
        List<Message> messageList = List.of(
                new Message("Message1", new User("Jose", "mazon01"), new Group("Grupo1", "grupo1", new User("Luis", "diaz01"), new ArrayList<>(), true),LocalDateTime.now()),
                new Message("Buenas", new User("Jose", "mazon01"), new Group("Grupo1", "grupo1", new User("Luis", "diaz01"), new ArrayList<>(), true),LocalDateTime.now())
        );

        //When
        Either<ErrorApp, Boolean> result = daoDB.saveMessages(messageList);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void saveMessages_fail_fileNotFound() throws Exception {
        //Given
        List<Message> messageList = List.of(
                new Message("Message1", new User("Jose", "mazon01"), new Group("Grupo1", "grupo1", new User("Luis", "diaz01"), new ArrayList<>(), true),LocalDateTime.now()),
                new Message("Buenas", new User("Jose", "mazon01"), new Group("Grupo1", "grupo1", new User("Luis", "diaz01"), new ArrayList<>(), true),LocalDateTime.now())
        );

        //When

        //Java Reflexion
        Field field = daoDB.getConfiguration().getClass().getDeclaredField("pathJsonMessages");
        field.setAccessible(true);
        field.set(daoDB.getConfiguration(), "fake/test/file.json");

        Either<ErrorApp, Boolean> result = daoDB.saveMessages(messageList);

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}