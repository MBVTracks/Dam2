package org.example.domain.service;

import org.example.dao.imp.UserRepository;
import org.example.domain.model.User;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) {
        User log = userRepository.getUserByName(username);

        if (log != null && log.getPassword().equals(password)) {
            return log;
        }

        return null;
    }
}
