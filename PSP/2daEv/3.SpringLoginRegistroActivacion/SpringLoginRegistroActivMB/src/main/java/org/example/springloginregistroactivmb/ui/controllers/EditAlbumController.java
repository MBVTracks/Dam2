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
public class EditAlbumController {
    private final AlbumService albumService;

    public EditAlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @GetMapping("/edit_album")
    public String showPage(@RequestParam int id, HttpSession session, Model model) {
        Album album = albumService.getAlbumById(id);
        model.addAttribute("album", album);

        if (session.getAttribute("user") == null) {
            model.addAttribute("error", "Username or password missing");
            return "index";
        }

        return "editAlbum";
    }

    @PostMapping("/edit_album")
    public String updateAlbum(@RequestParam int id,
                            @RequestParam String name,
                            @RequestParam double price,
                            @RequestParam String gender,
                            Model model) {

        Album album = new Album(name, gender, price);
        album.setId(id);
        albumService.update(album);
        model.addAttribute("album", album);

        return "redirect:/home";
    }
}
