package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.ADD_ALBUM_CONT)
public class AddAlbumController {
    private final AlbumService albumService;

    public AddAlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping
    public String addAlbum(@RequestParam String name,
                           @RequestParam String gender,
                           @RequestParam double price) {

        Album album = new Album(name, gender, price);
        albumService.save(album);

        return Constants.ADD_ALBUM;
    }
}
