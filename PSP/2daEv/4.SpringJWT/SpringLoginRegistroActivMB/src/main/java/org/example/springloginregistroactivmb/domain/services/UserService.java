package org.example.springloginregistroactivmb.domain.services;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.dao.imp.UserRepository;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.errors.*;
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

        if (log == null)
            throw new NotFoundException(Constants.USER_NOT_FOUND);
        if (!passwordEncoder.matches(password, log.getPassword()))
            throw new InvalidPasswordException(Constants.INCORRECT_PASSWORD);
        if (!log.isActivated())
            throw new NotActivatedException(Constants.USER_NOT_ACTIVATED);

        return log;
    }

    public void register(User user) {
        //Lanzar excepciones.
        if (user == null)
            throw new NotFoundException(Constants.USER_NOT_FOUND);
        if (userRepository.getUserByName(user.getUsername()) != null)
            throw new UserAlreadyExistException(Constants.USER_EXIST);
        if (user.getUsername().isBlank() || user.getPassword().isBlank() || user.getMail().isBlank())
            throw new FieldFilledException(Constants.FIELDS_REQUIRED);

        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        userRepository.register(user);
    }

    public User activateUser(String code) {
        User newUser = userRepository.getUserByCode(code);

        if (newUser == null)
            throw new NotFoundException(Constants.USER_NOT_FOUND);

        newUser.setActivated(true);
        return newUser;
    }
}
