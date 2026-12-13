package org.example.springloginregistroactivmb.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {
    private final AlbumService albumService;

    public HomeController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @GetMapping("/home")
    public String showHome(HttpSession session, Model model) {
        List<Album> albumList = albumService.getAll();
        model.addAttribute("albums", albumList);

        if (session.getAttribute("user") == null) {
            model.addAttribute("error", "Username or password missing");
            return "index";
        }

        return "home";
    }

    @PostMapping("/home")
    public String deleteAlbum(HttpSession session, Model model, @RequestParam int id) {
        model.addAttribute("delete", albumService.delete(id));
        showHome(session,model);
        return "/home";
    }
}
