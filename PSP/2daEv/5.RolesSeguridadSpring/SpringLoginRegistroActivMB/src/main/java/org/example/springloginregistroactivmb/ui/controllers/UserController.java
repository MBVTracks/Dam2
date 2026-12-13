package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(Constants.USERS)
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(Constants.ME)
    public User getUserByName(Authentication authentication) {
        String username = authentication.getName();
        return userService.getUserByName(username);
    }
}
