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
@RequestMapping(Constants.EDIT_ALBUM)
public class EditAlbumController {
    private final UserService userService;
    private final AlbumService albumService;

    public EditAlbumController(UserService userService, AlbumService albumService) {
        this.userService = userService;
        this.albumService = albumService;
    }

    @PutMapping
    public String updateAlbum(
                            @RequestParam int id,
                            @RequestParam String name,
                            @RequestParam double price,
                            @RequestParam String genre
    ) {

        String username = null;
        Authentication authentication = SecurityContextHolder.getContext()
                .getAuthentication();

        if (authentication != null) {
            username = authentication.getName();
        }

        User user = userService.getUserByName(username);

        Album album = albumService.getAlbumById(id);

        album.setId(id);
        album.setName(name);
        album.setPrice(price);
        album.setGenre(genre);
        album.setUser(user);

        albumService.update(album);

        return Constants.UPDATED_ALBUM;
    }
}
