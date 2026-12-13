package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(Constants.HOME)
public class HomeController {
    private final AlbumService albumService;

    public HomeController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @GetMapping
    public String showHome() {
        List<Album> albumList = albumService.getAll();

        return String.valueOf(albumList);
    }

    @PostMapping
    public String deleteAlbum(@RequestParam int id) {
        albumService.delete(id);

        return Constants.DELETE_ALBUM;
    }
}
