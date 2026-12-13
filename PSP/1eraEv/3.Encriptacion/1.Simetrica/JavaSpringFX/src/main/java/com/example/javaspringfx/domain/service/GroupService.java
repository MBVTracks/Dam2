package com.example.javaspringfx.domain.service;

import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.dao.imp.DaoGroup;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.validators.GroupValidator;
import com.example.javaspringfx.domain.validators.UserValidator;
import io.vavr.control.Either;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
public class GroupService {
    private final DaoGroup daoGroup;
    private final UserValidator userValidator;
    private final GroupValidator groupValidator;
    private final PasswordEncoder passwordEncoder;

    public GroupService(DaoGroup daoGroup, UserValidator userValidator, GroupValidator groupValidator, PasswordEncoder passwordEncoder) {
        this.daoGroup = daoGroup;
        this.userValidator = userValidator;
        this.groupValidator = groupValidator;
        this.passwordEncoder = passwordEncoder;
    }

    public Either<ErrorApp, Boolean> createGroup(Group group, User user){
        if (userValidator.validateUser(user).isRight() && groupValidator.validateGrupo(group).isRight()){
            String hashedPassword = passwordEncoder.encode(group.getPassword());
            group.setPassword(hashedPassword);
            return daoGroup.createGroup(group);
        }
        else
            return Either.left(new ErrorAppDatesNoValid(Constants.CREATE_GROUP_ERROR));
    }
    public Either<ErrorApp, Group> enterToGroup(String name, String password, User user){
        if (userValidator.validateUser(user).isRight() && userValidator.validatePassword(user).isRight()){
            Either<ErrorApp, Group> daoGroupName = daoGroup.getGroupByName(name);

            return daoGroupName.flatMap(g -> {
                if (passwordEncoder.matches(password, g.getPassword()) && g.isPublic())
                    return daoGroup.enterToGroup(name, user);
                else
                    return Either.left(new ErrorAppDatesNoValid(Constants.ENTER_GROUP_ERROR));
            });
        } else
            return Either.left(new ErrorAppDatesNoValid(Constants.USER_NOT_FOUND));
    }
    public Either<ErrorApp, List<Group>> getGroupsByUser(User user){
        if (userValidator.validateUser(user).isRight())
            return daoGroup.getGroupsByUser(user);
        else
            return Either.left(new ErrorAppDatesNoValid(Constants.GROUP_ERROR));
    }
    public Either<ErrorApp, Group> getGroupByName(String name){
        if (!(name.isBlank() || name.isEmpty()))
            return daoGroup.getGroupByName(name);
        else
            return Either.left(new ErrorAppDatesNoValid(Constants.GROUP_ERROR));
    }
    public Either<ErrorApp, Group> addUserToGroup(Group group, User user){
        if (userValidator.validateUser(user).isRight() && groupValidator.validateGrupo(group).isRight()){
            return daoGroup.addUserToGroup(group, user);
        } else{
            return Either.left(new ErrorAppDatesNoValid(Constants.ENTER_GROUP_ERROR));
        }
    }
}
