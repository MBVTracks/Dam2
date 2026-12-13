package org.example.springloginregistroactivmb.ui.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {
    @GetMapping("/welcome")
    public String showWelcome() {
        return "welcome";
    }
}
