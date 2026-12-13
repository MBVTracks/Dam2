package org.example.springloginregistroactivmb.domain.services;

import org.example.springloginregistroactivmb.dao.imp.UserRepository;
import org.example.springloginregistroactivmb.domain.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User login(String username, String password) {
        User log = userRepository.getUserByName(username);

        if (log != null
                && passwordEncoder.matches(password, log.getPassword())
                && log.isActivated()) {
            return log;
        }

        return null;
    }

    public void register(User user) {
        if (user == null)
            return;
        if (userRepository.getUserByName(user.getUsername()) != null)
            return;
        if (user.getUsername().isBlank() && user.getPassword().isBlank() || user.getMail().isBlank())
            return;

        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        userRepository.register(user);
    }

    public User activateUser(String code) {
        User newUser = userRepository.getUserByCode(code);

        if (newUser == null)
            return null;

        newUser.setActivated(true);
        return newUser;
    }
}
