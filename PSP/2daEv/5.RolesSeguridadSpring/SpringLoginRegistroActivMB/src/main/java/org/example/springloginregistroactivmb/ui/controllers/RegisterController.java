package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.components.MailComponent;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.springframework.web.bind.annotation.*;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping(Constants.REGISTER)
public class RegisterController {
    private final UserService userService;
    private final MailComponent mailComponent;

    public RegisterController(UserService userService, MailComponent mailComponent) {
        this.userService = userService;
        this.mailComponent = mailComponent;
    }

    @PostMapping
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String mail) {
        String code = generateCode();

        User user = new User(username, password, mail, false, code);
        userService.register(user);

        mailComponent.sendMail(mail,Constants.EMAIL_VERIFICATION, Constants.ACTIVATE_1 + code + Constants.ACTIVATE_2);
        return Constants.REGISTER_COMPLETE;
    }

    private static String generateCode() {
        byte []salt = new byte[16];
        SecureRandom sr = new SecureRandom();
        sr.nextBytes(salt);
        return Base64.getUrlEncoder().encodeToString(salt);
    }
}
