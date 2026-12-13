package com.example.javaspringfx.dao.imp;

import com.example.javaspringfx.common.Configuration;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.model.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.vavr.control.Either;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

@Log4j2
@Getter
@Component
public class DaoDB {
    private final Gson gson;
    private final Configuration configuration;
    private List<User> users;
    private List<Group> groups;
    private List<Message> messages;

    public DaoDB(Gson gson, Configuration configuration, List<User> users, List<Group> groups, List<Message> messages) {
        this.gson = gson;
        this.configuration = configuration;
        this.users = users;
        this.groups = groups;
        this.messages = messages;
    }

    //Users.
    public Either<ErrorApp, List<User>> loadUsers() {
        Type userListType = new TypeToken<ArrayList<User>>() {
        }.getType();

        users = null;
        try {
            users = gson.fromJson(
                    new FileReader(configuration.getPathJsonUsers()),
                    userListType);
            if (users == null) {
                users = new ArrayList<>();
            }
        } catch (FileNotFoundException e) {
            log.error(e.getMessage(), e);
            return Either.left(new ErrorAppDatesNoValid(e.getMessage()));
        }
        return Either.right(users);
    }

    public Either<ErrorApp, Boolean> saveUsers(List<User> users) {
        try (FileWriter w = new FileWriter(configuration.getPathJsonUsers())) {
            gson.toJson(users, w);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Either.left(new ErrorAppDatesNoValid(e.getMessage()));
        }
        return Either.right(true);
    }

    //Groups.
    public Either<ErrorApp, List<Group>> loadGroups(){
        Type groupListType = new TypeToken<ArrayList<Group>>(){
        }.getType();

        groups = null;
        try {
            groups = gson.fromJson(
                    new FileReader(configuration.getPathJsonGroups()),
                    groupListType);
            if (groups == null)
                groups = new ArrayList<>();
        } catch (FileNotFoundException e) {
            log.error(e.getMessage(), e);
            return Either.left(new ErrorAppDatesNoValid(e.getMessage()));
        }
        return Either.right(groups);
    }

    public Either<ErrorApp, Boolean> saveGroups(List<Group> groups){
        try (FileWriter writer = new FileWriter(configuration.getPathJsonGroups())){
                gson.toJson(groups, writer);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return Either.left(new ErrorAppDatesNoValid(e.getMessage()));
        }
        return Either.right(true);
    }

    //Messages.
    public Either<ErrorApp, List<Message>> loadMessages() {
        Type messageListType = new TypeToken<ArrayList<Message>>() {
        }.getType();

        messages = null;
        try {
            messages = gson.fromJson(
                    new FileReader(configuration.getPathJsonMessages()),
                    messageListType);
            if (messages == null) {
                messages = new ArrayList<>();
            }
        } catch (FileNotFoundException e) {
            log.error(e.getMessage(), e);
            return Either.left(new ErrorAppDatesNoValid(e.getMessage()));
        }
        return Either.right(messages);
    }

    public Either<ErrorApp, Boolean> saveMessages(List<Message> messages){
        try (FileWriter writer = new FileWriter(configuration.getPathJsonMessages())){
            gson.toJson(messages, writer);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return Either.left(new ErrorAppDatesNoValid(e.getMessage()));
        }
        return Either.right(true);
    }
}
