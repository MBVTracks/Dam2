package com.example.javaspringfx.dao.imp.unit;

import com.example.javaspringfx.common.seguridad.asimetrico.GenerateKeys;
import com.example.javaspringfx.dao.imp.DaoDB;
import com.example.javaspringfx.dao.imp.DaoUser;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class DaoUserTest {

    @Mock
    DaoDB daoDB;
    @Mock
    GenerateKeys generateKeys;

    @InjectMocks
    DaoUser daoUser;

    @Test
    void registerRight() {
        //Given
        User user = new User("Manuel", "manuelit26");
        List<User> userList = new ArrayList<>();

        when(daoDB.loadUsers()).thenReturn(Either.right(userList));
        doNothing().when(generateKeys).generateUserKeys(any(), anyString());
        when(daoDB.saveUsers(userList)).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Boolean> result = daoUser.register(user, user.getPassword());

        //Then
        assertThat(result.get()).isTrue();
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void registerLeft(){
        //Given
        User user = new User("Manuel", "manuelit26");

        when(daoDB.loadUsers()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error.")));

        //When
        Either<ErrorApp, Boolean> result = daoUser.register(user, user.getPassword());

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getUserByNameRight() {
        //Given
        User user = new User("Manuel", "manuelit26");
        List<User> userList = new ArrayList<>();

        userList.add(user);
        when(daoDB.loadUsers()).thenReturn(Either.right(userList));

        //When
        Either<ErrorApp, User> result = daoUser.getUserByName(user.getName());

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).isEqualTo(user);
    }

    @Test
    void getUserByNameLeft(){
        //Given
        when(daoDB.loadUsers()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error al cargar usuario.")));

        //When
        Either<ErrorApp, User> result = daoUser.getUserByName("Manuel");

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}