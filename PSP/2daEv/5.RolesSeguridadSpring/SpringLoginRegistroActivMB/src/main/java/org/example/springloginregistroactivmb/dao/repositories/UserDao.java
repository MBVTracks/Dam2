package org.example.springloginregistroactivmb.dao.repositories;

import org.example.springloginregistroactivmb.domain.model.User;

public interface UserDao {
    User getUserByName(String name);
    User getUserByCode(String code);
    void register(User user);
}
