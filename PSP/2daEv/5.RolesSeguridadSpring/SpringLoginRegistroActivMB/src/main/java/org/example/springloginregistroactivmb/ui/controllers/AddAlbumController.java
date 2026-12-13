package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.model.User;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.example.springloginregistroactivmb.domain.services.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.ADD_ALBUM_CONT)
public class AddAlbumController {
    private final UserService userService;
    private final AlbumService albumService;

    public AddAlbumController(UserService userService, AlbumService albumService) {
        this.userService = userService;
        this.albumService = albumService;
    }

    @PostMapping
    public String addAlbum(@RequestParam String name,
                           @RequestParam String genre,
                           @RequestParam double price) {

        String username = null;
        Authentication authentication = SecurityContextHolder.getContext()
                .getAuthentication();

        if (authentication != null) {
            username = authentication.getName();
        }

        User user = userService.getUserByName(username);

        Album album = new Album(name, genre, price, user);
        albumService.save(album);

        return Constants.ADD_ALBUM;
    }
}
