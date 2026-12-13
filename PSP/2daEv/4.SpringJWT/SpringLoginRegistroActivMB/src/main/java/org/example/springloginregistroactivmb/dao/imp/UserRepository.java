package org.example.springloginregistroactivmb.dao.imp;

import org.example.springloginregistroactivmb.dao.UserDao;
import org.example.springloginregistroactivmb.domain.model.User;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class UserRepository implements UserDao {
    private final List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    @Override
    public User getUserByName(String name) {
        return users.stream().filter(user -> user.getUsername().equals(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public User getUserByCode(String code) {
        return users.stream().filter(user -> code.equals(user.getCode()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void register(User user) {
        user.setId(users.size() + 1);
        users.add(user);
    }
}
