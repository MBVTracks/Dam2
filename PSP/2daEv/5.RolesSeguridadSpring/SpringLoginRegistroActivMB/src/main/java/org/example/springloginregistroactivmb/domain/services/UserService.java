package org.example.springloginregistroactivmb.domain.services;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.dao.repositories.imp.RoleRepository;
import org.example.springloginregistroactivmb.dao.repositories.imp.UserRepository;
import org.example.springloginregistroactivmb.domain.model.Role;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.errors.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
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

        Role role = roleRepository.getRoleByRoleName(Constants.USER);
        user.setRoles(List.of(role));

        userRepository.register(user);
    }

    @Transactional
    public User activateUser(String code) {
        User newUser = userRepository.getUserByCode(code);

        if (newUser == null)
            throw new NotFoundException(Constants.USER_NOT_FOUND);

        newUser.setActivated(true);
        return newUser;
    }

    public User getUserByName(String name) {
        return userRepository.getUserByName(name);
    }
}
