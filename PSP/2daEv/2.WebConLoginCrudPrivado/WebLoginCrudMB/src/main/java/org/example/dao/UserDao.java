package org.example.dao;

import org.example.domain.model.User;

public interface UserDao {
    User getUserByName(String name);
}
