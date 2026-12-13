package com.example.javaspringfx.dao.imp;

import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.User;
import io.vavr.control.Either;
import lombok.Getter;
import org.springframework.stereotype.Repository;
import java.util.List;

@Getter
@Repository
public class DaoGroup {
    private final DaoDB db;
    private final DaoUser daoUser;

    public DaoGroup(DaoDB db, DaoUser daoUser) {
        this.db = db;
        this.daoUser = daoUser;
    }

    public Either<ErrorApp, Boolean> createGroup(Group group){
        Either<ErrorApp, List<Group>> result = db.loadGroups();

        return result.flatMap(g -> {
            if (g.stream().anyMatch(group1 -> group1.getName().equals(group.getName())))
                return Either.left(new ErrorAppDatesNoValid(Constants.GROUP_ALREADY_EXIST));

            int maxId = g.stream()
                    .mapToInt(Group::getId)
                    .max()
                    .orElse(0);
            group.setId(maxId + 1);
            g.add(group);

            return db.saveGroups(g);
        });
    }

    public Either<ErrorApp, Group> enterToGroup(String name, User user){
        Either<ErrorApp, List<Group>> result = db.loadGroups();

        return result.flatMap(g -> {
           Group groupDb = g.stream()
                   .filter(group1 -> group1.getName().equals(name))
                   .findFirst()
                   .orElse(null);
           if (groupDb == null)
               return Either.left(new ErrorAppDatesNoValid(Constants.GROUP_ERROR));
           if (!groupDb.getUsers().contains(user)){
               groupDb.getUsers().add(user);
               return db.saveGroups(g).map(s -> groupDb);
           }
           return Either.right(groupDb);
        });
    }

    public Either<ErrorApp, List<Group>> getGroupsByUser(User user){
        Either<ErrorApp, List<Group>> result = db.loadGroups();

        return result.map(g -> g.stream()
                    .filter(group -> group.getUsers()
                            .stream()
                            .anyMatch(user1 -> user1.getName().equals(user.getName())))
                    .toList());
    }

    public Either<ErrorApp, Group> getGroupByName(String name){
        Either<ErrorApp, List<Group>> result = db.loadGroups();

        return result.flatMap(g -> {
           Group groupDb = g.stream().filter(group -> group.getName().equals(name))
                   .findFirst()
                   .orElse(null);
           if (groupDb != null)
               return Either.right(groupDb);
           else
               return Either.left(new ErrorAppDatesNoValid(Constants.GROUP_ERROR));
        });
    }

    public Either<ErrorApp, Group> addUserToGroup(Group group, User user){
        Either<ErrorApp, User> user1 = daoUser.getUserByName(user.getName());

        if (user1.isLeft())
            return Either.left(user1.getLeft());
        User uDb = user1.get();

        Either<ErrorApp, Group> groupDb = getGroupByName(group.getName());
        if (groupDb.isLeft())
            return Either.left(groupDb.getLeft());
        Group gDb = groupDb.get();

        Either<ErrorApp, List<Group>> groupList = db.loadGroups();
        if (groupList.isLeft())
            return Either.left(groupList.getLeft());

        List<Group> groupsDb = groupList.get();

        if (!gDb.getUsers().contains(uDb)){
            gDb.getUsers().add(uDb);

            for (int i = 0; i < groupsDb.size(); i++) {
                if (groupsDb.get(i).getName().equals(gDb.getName()))
                    groupsDb.set(i,gDb);
            }

            Either<ErrorApp, Boolean> saveDb = db.saveGroups(groupsDb);

            if (saveDb.isLeft())
                return Either.left(saveDb.getLeft());
        }
        return Either.right(gDb);
    }
}
