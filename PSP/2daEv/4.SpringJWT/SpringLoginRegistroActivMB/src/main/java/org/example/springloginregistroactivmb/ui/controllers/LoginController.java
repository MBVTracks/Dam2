package org.example.springloginregistroactivmb.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.apache.tomcat.util.bcel.Const;
import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.example.springloginregistroactivmb.security.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.LOGIN2)
public class LoginController {
    private final JwtService jwtService;
    private final UserService userService;

    public LoginController(JwtService jwtService, UserService userService) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping
    public String login(@RequestParam String username,
                        @RequestParam String password){

        User user = userService.login(username, password);
        return jwtService.generateToken(user.getUsername());
    }
}
