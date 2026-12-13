package com.example.javaspringfx.domain.service;

import com.example.javaspringfx.dao.imp.DaoGroup;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.validators.GroupValidator;
import com.example.javaspringfx.domain.validators.UserValidator;
import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GroupServiceTest {

    @Mock
    DaoGroup daoGroup;
    @Mock
    UserValidator userValidator;
    @Mock
    GroupValidator groupValidator;
    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    GroupService groupService;

    @Test
    void createGroupRight() {
        //Given
        User user = new User("Javier", "jj01");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), false);

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(groupValidator.validateGrupo(group)).thenReturn(Either.right(null));
        when(passwordEncoder.encode(group.getPassword())).thenReturn("Success");
        when(daoGroup.createGroup(group)).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Boolean> result = groupService.createGroup(group, user);

        //Then
        assertThat(result.get()).isTrue();
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void createGroupLeft(){
        //Given
        User user = new User("Javier", "jj01");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), false);

        when(userValidator.validateUser(user)).thenReturn(Either.left(new ErrorAppDatesNoValid("Grupo no válido")));

        //When
        Either<ErrorApp, Boolean> result = groupService.createGroup(group, user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void enterToGroupRight() {
        //Given
        User user = new User("Javier", "jj01");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), true);

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(userValidator.validatePassword(user)).thenReturn(Either.right(null));
        when(daoGroup.getGroupByName(group.getName())).thenReturn(Either.right(group));
        when(passwordEncoder.matches(group.getPassword(), group.getPassword())).thenReturn(true);
        when(daoGroup.enterToGroup(group.getName(),user)).thenReturn(Either.right(group));

        //When
        Either<ErrorApp, Group> result = groupService.enterToGroup(group.getName(), group.getPassword(), user);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void enterToGroupLeft(){
        //Given
        User user = new User("Javier", "jj01");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), true);

        when(userValidator.validateUser(user)).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no valido.")));

        //When
        Either<ErrorApp, Group> result = groupService.enterToGroup(group.getName(), group.getPassword(), user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getGroupsByUserRight() {
        //Given
        User user = new User("Javier", "jj01");
        List<Group> groupList = List.of(new Group("grupo1","quevedo", user, new ArrayList<>(), true));

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(daoGroup.getGroupsByUser(user)).thenReturn(Either.right(groupList));

        //When
        Either<ErrorApp, List<Group>> result = groupService.getGroupsByUser(user);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void getGroupByUserLeft(){
        //Given
        User user = new User("Javier", "jj01");

        when(userValidator.validateUser(user)).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no encontrado.")));

        //When
        Either<ErrorApp, List<Group>> result = groupService.getGroupsByUser(user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getGroupByNameRight() {
        //Given
        String name = "Julian";
        Group group = new Group("grupo1", "quevedo2", new User(name, "jj03"), new ArrayList<>(), true);

        when(daoGroup.getGroupByName(name)).thenReturn(Either.right(group));

        //When
        Either<ErrorApp, Group> result = groupService.getGroupByName(name);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void getGroupByNameLeft(){
        //Given
        String name = "null";
        when(daoGroup.getGroupByName(name)).thenReturn(Either.left(new ErrorAppDatesNoValid("No se encontro el nombre del grupo.")));

        //When
        Either<ErrorApp, Group> result = groupService.getGroupByName(name);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void addUserToGroupRight() {
        //Given
        User user = new User("Javier", "jj01");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), true);

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(groupValidator.validateGrupo(group)).thenReturn(Either.right(null));
        when(daoGroup.addUserToGroup(group, user)).thenReturn(Either.right(group));

        //When
        Either<ErrorApp, Group> result = groupService.addUserToGroup(group, user);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void addUserToGroupLeft(){
        //Given
        User user = new User("Javier", "jj01");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), true);

        when(userValidator.validateUser(user)).thenReturn(Either.right(null));
        when(groupValidator.validateGrupo(group)).thenReturn(Either.left(new ErrorAppDatesNoValid("Grupo no valido.")));

        //When
        Either<ErrorApp, Group> result = groupService.addUserToGroup(group, user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}