package com.example.javaspringfx.dao.imp.integration;

import com.example.javaspringfx.dao.imp.DaoGroup;
import com.example.javaspringfx.dao.imp.DaoUser;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@ActiveProfiles("test")
class DaoGroupIntegrationTest {

    @Autowired
    DaoUser daoUser;
    @Autowired
    DaoGroup daoGroup;

    @BeforeEach
    void setUp() {
        try (FileWriter w = new FileWriter(daoGroup.getDb().getConfiguration().getPathJsonGroups())){
            w.write("[]");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void enterToGroup_success() {
        //Given
        User user = new User("Luis", "lrobertovazquez04");
        Group group = new Group("cochesDeportivos", "bmw", new User("Jose", "calleja01"), new ArrayList<>(), true);

        group.getUsers().add(user);

        //When
        try (FileWriter wGroup = new FileWriter(daoGroup.getDb().getConfiguration().getPathJsonGroups())) {
            daoGroup.getDb().getGson().toJson(List.of(group), wGroup);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Either<ErrorApp, Group> result = daoGroup.enterToGroup(group.getName(), user);

        //Then
        assertThat(result.isRight()).isTrue();
        assertThat(result.get().getUsers())
                .extracting(User::getName)
                .contains("Luis");
    }

    @Test
    void enterToGroup_fail_notFound() {
        //Given
        User user = new User("Luis", "lrobertovazquez04");
        Group group = new Group("cochesDeportivos", "bmw", new User("Jose", "calleja01"), new ArrayList<>(), true);

        //When
        try (FileWriter wGroup = new FileWriter(daoGroup.getDb().getConfiguration().getPathJsonGroups())) {
            daoGroup.getDb().getGson().toJson(List.of(group), wGroup);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Either<ErrorApp, Group> result = daoGroup.enterToGroup("Grupito", user);

        //Then
        assertThat(result.isLeft()).isTrue();
    }

    @Test
    void addUserToGroup_success() {
        //Given
        User user = new User("Miguel", "meta092");
        Group group = new Group("EthBros", "evm1", new User("Vitalik", "vb01"), new ArrayList<>(), true);
        List<Group> groupList = new ArrayList<>();

        group.getUsers().add(user);
        groupList.add(group);

        //When
        try (FileWriter wUser = new FileWriter(daoUser.getDb().getConfiguration().getPathJsonUsers())) {
            daoUser.getDb().getGson().toJson(List.of(user), wUser);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileWriter wGroup = new FileWriter(daoGroup.getDb().getConfiguration().getPathJsonGroups())) {
            daoGroup.getDb().getGson().toJson(groupList, wGroup);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Either<ErrorApp, Group> result = daoGroup.addUserToGroup(group, user);
        //Then

        assertThat(result.isRight()).isTrue();
        assertThat(result.get().getUsers())
                .extracting(User::getName)
                .contains("Miguel");
    }

    @Test
    void addUserToGroup_fail_userNotFound(){
        //Given
        User user = new User("Miguel", "meta092");
        Group group = new Group("EthBros", "evm1", new User("Vitalik", "vb01"), new ArrayList<>(), true);
        List<Group> groupList = new ArrayList<>();

        group.getUsers().add(user);
        groupList.add(group);

        //When
        try (FileWriter wGroup = new FileWriter(daoGroup.getDb().getConfiguration().getPathJsonGroups())) {
            daoGroup.getDb().getGson().toJson(groupList, wGroup);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Either<ErrorApp, Group> result = daoGroup.addUserToGroup(group, new User("Jose", "lele01"));

        //Then
        assertThat(result.isLeft()).isTrue();
    }
}