package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.components.MailComponent;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.security.SecureRandom;
import java.util.Base64;

@Controller
public class RegisterController {
    private final UserService userService;
    private final MailComponent mailComponent;

    public RegisterController(UserService userService, MailComponent mailComponent) {
        this.userService = userService;
        this.mailComponent = mailComponent;
    }

    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String mail,
                           Model model) {

        String code = generateCode();
        User user = new User(username, password, mail, false);
        user.setCode(code);
        userService.register(user);

        mailComponent.sendMail(mail,"email verification.","<html><a href=\"http://localhost:8080/activation?code=" + code + "\">Active account.</a><html>");
        model.addAttribute("email", mail);

        return "redirect:/welcome";
    }

    private static String generateCode() {
        byte []salt = new byte[16];
        SecureRandom sr = new SecureRandom();
        sr.nextBytes(salt);
        return Base64.getUrlEncoder().encodeToString(salt);
    }
}
