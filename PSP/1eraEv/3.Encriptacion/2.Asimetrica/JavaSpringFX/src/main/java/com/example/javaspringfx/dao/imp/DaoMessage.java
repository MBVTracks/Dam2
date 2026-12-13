package com.example.javaspringfx.dao.imp;

import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.Message;
import io.vavr.control.Either;
import lombok.Getter;
import org.springframework.stereotype.Repository;

import java.util.List;

@Getter
@Repository
public class DaoMessage {
    private final DaoDB db;
    private final DaoGroup daoGroup;

    public DaoMessage(DaoDB db, DaoGroup daoGroup) {
        this.db = db;
        this.daoGroup = daoGroup;
    }

    public Either<ErrorApp, Boolean> createMessage(Message message){
        Either<ErrorApp, List<Message>> result = db.loadMessages();

        return result.flatMap(m -> {
            m.add(message);
            return db.saveMessages(m);
        });
    }

    public Either<ErrorApp, List<Message>> getMessages(String name){
        Either<ErrorApp, Group> groupResult = daoGroup.getGroupByName(name);

        if (groupResult.isLeft()){
            return Either.left(groupResult.getLeft());
        }

        Group group = groupResult.get();
        Either<ErrorApp, List<Message>> result = db.loadMessages();

        return result.flatMap(m -> {
            List<Message> messagesDb = m.stream()
                    .filter(message -> message.getGroup() != null &&
                            message.getGroup().getId() == group.getId())
                    .toList();
            return Either.right(messagesDb);
        });
    }
}
