package com.example.javaspringfx.dao.imp.unit;

import com.example.javaspringfx.dao.imp.DaoDB;
import com.example.javaspringfx.dao.imp.DaoGroup;
import com.example.javaspringfx.dao.imp.DaoUser;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DaoGroupTest {

    @Mock
    DaoDB daoDB;
    @Mock
    DaoUser daoUser;

    @InjectMocks
    DaoGroup daoGroup;

    @Test
    void createGroupRight() {
        //Given
        Group group = new Group("grupo1","quevedo2dam", new User("Jose", "jose2"), new ArrayList<>(), false);
        List<Group> groupList = new ArrayList<>();

        when(daoDB.loadGroups()).thenReturn(Either.right(groupList));
        when(daoDB.saveGroups(groupList)).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Boolean> result = daoGroup.createGroup(group);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get()).isTrue();
    }

    @Test
    void createGroupLeft(){
       //Given
        Group group = new Group("grupo1","quevedo2dam", new User("Jose", "jose2"), new ArrayList<>(), false);

        when(daoDB.loadGroups()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error.")));

       //When
        Either<ErrorApp, Boolean> result = daoGroup.createGroup(group);

       //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void enterToGroupRight() {
        //Given
        Group group = new Group("grupo1","quevedo2dam", new User("Manuel", "tinglado01"), new ArrayList<>(), false);
        User user = new User("Jose", "joser22");
        group.getUsers().add(user);
        List<Group> groupList = new ArrayList<>();
        groupList.add(group);

        when(daoDB.loadGroups()).thenReturn(Either.right(groupList));
        when(daoDB.saveGroups(groupList)).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Group> result = daoGroup.enterToGroup(group.getName(), user);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(group.getUsers()).contains(user);
    }

    @Test
    void enterToGroupLeft() {
        //Given
        Group group = new Group("grupo1","quevedo2dam", new User("Manuel", "tinglado01"), new ArrayList<>(), false);
        User user = new User("Jose", "joser22");
        group.getUsers().add(user);

        when(daoDB.loadGroups()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error.")));

        //When
        Either<ErrorApp, Group> result = daoGroup.enterToGroup(group.getName(), user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getGroupsByUserRight() {
        //Given
        User user = new User("Jose", "joser22");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), false);
        List<Group> groupList = new ArrayList<>();
        groupList.add(group);

        when(daoDB.loadGroups()).thenReturn(Either.right(groupList));

        //When
        Either<ErrorApp, List<Group>> result = daoGroup.getGroupsByUser(user);

        //Then
        assertThat(result.isRight()).isTrue();
    }

    @Test
    void getGroupsByUserLeft(){
        //Given
        User user = new User("Jose", "joser22");

        when(daoDB.loadGroups()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error al encontrar el grupo.")));

        //When
        Either<ErrorApp, List<Group>> result = daoGroup.getGroupsByUser(user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void getGroupByNameRight() {
        //Give
        User user = new User("Jose", "joser22");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), true);
        List<Group> groupList = new ArrayList<>();
        groupList.add(group);

        when(daoDB.loadGroups()).thenReturn(Either.right(groupList));

        //When
        Either<ErrorApp, Group> result = daoGroup.getGroupByName(group.getName());

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get().getName()).isEqualTo("grupo1");
    }

    @Test
    void getGroupByNameLeft() {
        //Give
        User user = new User("Jose", "joser22");
        Group group = new Group("grupo1","quevedo2dam", user, new ArrayList<>(), true);

        when(daoDB.loadGroups()).thenReturn(Either.left(new ErrorAppDatesNoValid("Error, el grupo no existe.")));

        //When
        Either<ErrorApp, Group> result = daoGroup.getGroupByName(group.getName());

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void addUserToGroupRight() {
        //Given
        User user = new User("Jose", "joser22");
        Group group = new Group("grupo1","quevedo2dam", new User("Luis", "jl09"), new ArrayList<>(), true);
        group.getUsers().add(user);
        List<Group> groupList = new ArrayList<>();
        groupList.add(group);

        when(daoUser.getUserByName(user.getName())).thenReturn(Either.right(user));
        when(daoDB.loadGroups()).thenReturn(Either.right(groupList));
        when(daoGroup.getGroupByName(group.getName())).thenReturn(Either.right(group));
        when(daoDB.saveGroups(groupList)).thenReturn(Either.right(true));

        //When
        Either<ErrorApp, Group> result = daoGroup.addUserToGroup(group, user);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get().getUsers()).contains(user);
    }

    @Test
    void addUserToGroupLeft(){
        //Given
        User user = new User("Jose", "joser22");
        Group group = new Group("grupo1","quevedo2dam", new User("Luis", "jl09"), new ArrayList<>(), true);

        when(daoUser.getUserByName(user.getName())).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no encontrado.")));

        //When
        Either<ErrorApp, Group> result = daoGroup.addUserToGroup(group, user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}