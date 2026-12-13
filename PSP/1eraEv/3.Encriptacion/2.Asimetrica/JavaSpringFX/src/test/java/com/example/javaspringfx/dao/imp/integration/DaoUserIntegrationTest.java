package com.example.javaspringfx.dao.imp.integration;

import com.example.javaspringfx.common.seguridad.asimetrico.GenerateKeys;
import com.example.javaspringfx.dao.imp.DaoUser;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.model.User;
import com.google.gson.reflect.TypeToken;
import io.vavr.control.Either;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;

@Log4j2
@SpringBootTest
@ActiveProfiles("test")
class DaoUserIntegrationTest {

    @Autowired
    DaoUser daoUser;

    @MockitoBean
    GenerateKeys generateKeys;

    @BeforeEach
    void setUp() {
        try (FileWriter w = new FileWriter(daoUser.getDb().getConfiguration().getPathJsonUsers())) {
            w.write("[]");
        } catch (IOException e) {
            log.error(e.getMessage());
        }

        doNothing().when(generateKeys).generateUserKeys(any(), anyString());
    }

    @Test
    void registerIntegration_success(){
        //Given
        User user = new User("Manuel", "manuelit26");
        List<User> userList = new ArrayList<>();

        //When
        Either<ErrorApp, Boolean> result = daoUser.register(user, user.getPassword());

        Type userListType = new TypeToken<ArrayList<User>>() {
        }.getType();
        try {
            userList = daoUser.getDb().getGson().fromJson(
                    new FileReader(daoUser.getDb().getConfiguration().getPathJsonUsers()),
                    userListType);
            if (userList == null) {
                userList = new ArrayList<>();
            }
        } catch (FileNotFoundException e) {
            log.error(e.getMessage());
        }

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(userList)
                .extracting(User::getName)
                .contains("Manuel");
    }

    @Test
    void registerIntegration_fail_userAlreadyExist(){
        //Given
        User user = new User("Manuel", "manuelit26");

        daoUser.register(user, user.getPassword());

        //When
        Either<ErrorApp, Boolean> result = daoUser.register(user, user.getPassword());

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getUserByNameIntegration_success(){
        //Given
        User user = new User("Manuel", "manuelit26");
        List<User> userList = new ArrayList<>();
        userList.add(user);

        //When
        try (FileWriter w = new FileWriter(daoUser.getDb().getConfiguration().getPathJsonUsers())) {
            daoUser.getDb().getGson().toJson(userList, w);
        } catch (IOException e) {
            log.error(e.getMessage());
        }

        Either<ErrorApp, User> result = daoUser.getUserByName(user.getName());

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get().getName()).isEqualTo("Manuel");
    }

    @Test
    void getUserByNameIntegration_fail_notFound(){
        //Given
        //When
        Either<ErrorApp, User> result = daoUser.getUserByName("Paco");

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}