package com.example.javaspringfx.dao.imp.unit;

import com.example.javaspringfx.common.Configuration;
import com.example.javaspringfx.dao.imp.DaoDB;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.vavr.control.Either;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@Log4j2
@ExtendWith(MockitoExtension.class)
class DaoDbTest {

    @Mock
    Gson gson;
    @Mock
    Configuration configuration;

    @InjectMocks
    DaoDB daoDB;

    @Test
    void loadUsersRight() {
        //Given
        when(configuration.getPathJsonUsers()).thenReturn("src/test/resources/data/users-test.json");

        //When
        List<User> userList = List.of(
                new User("Juan", "hawkings034"),
                new User("Alejandro", "zogar93")
        );

        Type userListType = new TypeToken<ArrayList<User>>() {
        }.getType();

        when(gson.fromJson(any(FileReader.class), eq(userListType))).thenReturn(userList);

        Either<ErrorApp, List<User>> result = daoDB.loadUsers();

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).hasSize(2);
        assertThat(result.get()).extracting(User::getName).contains("Juan");
        assertThat(result.get().get(1).getName()).isEqualTo("Alejandro");
    }

    @Test
    void loadUsersLeft(){
        //Given
        when(configuration.getPathJsonUsers()).thenReturn("src/test/resources/data/usersTest.json");

        //When
        Either<ErrorApp, List<User>> result = daoDB.loadUsers();

        //Then
        assertThat(result.isLeft()).isTrue();
        assertThat(result.getLeft()).isInstanceOf(ErrorAppDatesNoValid.class);
    }

    @Test
    void saveUsersRight() {
        //Given
        when(configuration.getPathJsonUsers()).thenReturn("src/test/resources/data/users-test.json");

        //When
        List<User> userList = List.of(
                new User("Juan", "hawkings034"),
                new User("Alejandro", "zogar93")
        );

        doNothing().when(gson).toJson(eq(userList), any(FileWriter.class));

        Either<ErrorApp, Boolean> result = daoDB.saveUsers(userList);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void saveUsersLeft(){
        //Given
        when(configuration.getPathJsonUsers()).thenReturn("src/test/resources/data/users-test.json");

        //When
        List<User> userList = List.of(
                new User("Juan", "hawkings034"),
                new User("Alejandro", "zogar93")
        );

        doThrow(new RuntimeException("Error of write.")).when(gson).toJson(eq(userList), any(FileWriter.class));

        Either<ErrorApp, Boolean> result = daoDB.saveUsers(userList);

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}