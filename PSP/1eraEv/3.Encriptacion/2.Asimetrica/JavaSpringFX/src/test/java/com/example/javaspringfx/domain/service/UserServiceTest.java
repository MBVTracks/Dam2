package com.example.javaspringfx.domain.service;

import com.example.javaspringfx.common.seguridad.asimetrico.GenerateKeys;
import com.example.javaspringfx.dao.imp.DaoUser;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.validators.UserValidator;
import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.security.KeyStore;
import java.security.cert.Certificate;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    DaoUser daoUser;
    @Mock
    UserValidator userValidator;
    @Mock
    PasswordEncoder passwordEncoder;
    @Mock
    GenerateKeys generateKeys;

    @InjectMocks
    UserService userService;

    @Test
    void registerRight() {
        //Given
        User user = new User("Manuel", "manuelit26");

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(userValidator.validatePassword(user)).thenReturn(Either.right(null));
        when(daoUser.register(user, user.getPassword())).thenReturn(Either.right(true));
        when(passwordEncoder.encode(user.getPassword())).thenReturn("Success.");
        //When
        Either<ErrorApp, Boolean> result = userService.register(user);
        //Then
        assertThat(result.get()).isTrue();
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void registerLeft() {
        //Given
        User user = new User("Julian", "jj127");

        when(userValidator.validateUser(user)).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no válido.")));
        //When
        Either<ErrorApp, Boolean> result = userService.register(user);
        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void loginRight() throws Exception{
        //Given
        User user = new User("Manuel", "manuelit26");
        KeyStore keyStoreMock = mock(KeyStore.class);
        KeyStore.PrivateKeyEntry privateKeyEntry = mock(KeyStore.PrivateKeyEntry.class);
        Certificate certificateMock = mock(Certificate.class);

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(userValidator.validatePassword(user)).thenReturn(Either.right(null));
        when(daoUser.getUserByName(user.getName())).thenReturn(Either.right(user));
        when(passwordEncoder.matches(user.getPassword(), user.getPassword())).thenReturn(true);

        doNothing().when(generateKeys).generateKeyStore();
        when(generateKeys.getKeyStore()).thenReturn(keyStoreMock);
        when(keyStoreMock.getEntry(anyString(), any(KeyStore.ProtectionParameter.class)))
                .thenReturn(privateKeyEntry);

        when(keyStoreMock.getCertificate(any())).thenReturn(certificateMock);

        //When
        Either<ErrorApp, User> result = userService.login(user);
        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).isEqualTo(user);
    }

    @Test
    void loginLeft() {
        //Given
        User user = new User("Julian", "jj127");

        when(userValidator.validateUser(user)).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no encontrado.")));

        //When
        Either<ErrorApp, User> result = userService.login(user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getUserByNameRight() {
        //Given
        String name = "Manuel";
        User user = new User(name, "manuelit26");

        when(daoUser.getUserByName(name)).thenReturn(Either.right(user));

        //When
        Either<ErrorApp, User> result = userService.getUserByName(name);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).isEqualTo(user);
    }

    @Test
    void getUserByNameLeft() {
        //Given
        String name = "Julian";

        when(daoUser.getUserByName(name)).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no encontrado.")));

        //When
        Either<ErrorApp, User> result = userService.getUserByName(name);

        //Then
        assertThat(result.isLeft()).isTrue();
        assertThat(result.getLeft()).isInstanceOf(ErrorAppDatesNoValid.class);
    }
}