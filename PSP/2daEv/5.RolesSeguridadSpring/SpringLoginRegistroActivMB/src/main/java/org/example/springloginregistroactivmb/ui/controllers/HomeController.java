package org.example.springloginregistroactivmb.ui.controllers;

import jakarta.annotation.security.RolesAllowed;
import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(Constants.HOME)
public class HomeController {
    private final AlbumService albumService;

    public HomeController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @GetMapping(Constants.HOME_ALBUMS)
    @RolesAllowed(Constants.ADMIN)
    public List<Album> showAllAlbums() {
        return albumService.getAll();
    }

    @GetMapping(Constants.HOME_ALBUMS_USER)
    @RolesAllowed(Constants.USER)
    public List<Album> showAlbumsByUser() {
        String username = null;
        Authentication authentication = SecurityContextHolder.getContext()
                .getAuthentication();

        if (authentication != null) {
            username = authentication.getName();
        }

        return albumService.getAlbumsByUser(username);
    }

    @PostMapping
    public String deleteAlbum(@RequestParam int id) {
        albumService.delete(id);
        return Constants.DELETE_ALBUM;
    }
}
