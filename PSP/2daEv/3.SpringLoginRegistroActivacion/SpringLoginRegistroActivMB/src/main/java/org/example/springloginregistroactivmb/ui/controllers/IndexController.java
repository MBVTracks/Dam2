package org.example.springloginregistroactivmb.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexController {
    private final UserService userService;

    public IndexController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/index")
    public String showIndex() {
       return "index";
    }

    @PostMapping("/index")
    public String login(HttpSession httpSession,
                        @RequestParam String username,
                        @RequestParam String password,
                        Model model){

        User user = userService.login(username, password);

        if (user == null) {
            model.addAttribute("error", "Username or password missing");
            return "index";
        }

        httpSession.setAttribute("user", user);
        return "redirect:/home";
    }
}
