package org.example.dao.imp;

import org.example.dao.UserDao;
import org.example.domain.model.User;

public class UserRepository implements UserDao {
    private final User user;

    public UserRepository() {
        this.user = new User(1, "quevedodam2", "quevedodam2");
    }

    @Override
    public User getUserByName(String name) {
        if (user.getUsername().equals(name))
            return user;

        return null;
    }
}
