package org.example.springloginregistroactivmb.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AddAlbumController {
    private final AlbumService albumService;

    public AddAlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @GetMapping("/add_album")
    public String showPage(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            model.addAttribute("error", "Username or password missing");
            return "index";
        }

        return "addAlbum";
    }

    @PostMapping("/add_album")
    public String addAlbum(@RequestParam String name,
                           @RequestParam String gender,
                           @RequestParam double price,
                           Model model) {

        Album album = new Album(name, gender, price);
        albumService.save(album);
        model.addAttribute("album", album);

        return "redirect:/home";
    }
}
