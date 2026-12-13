package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ActivationController {
    private final UserService userService;

    public ActivationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/activation")
    public String showActivation(@RequestParam String code) {
        User user = userService.activateUser(code);

        if (user == null)
            return "redirect:https://www.southparkstudios.com/404";

        return "activation";
    }
}
