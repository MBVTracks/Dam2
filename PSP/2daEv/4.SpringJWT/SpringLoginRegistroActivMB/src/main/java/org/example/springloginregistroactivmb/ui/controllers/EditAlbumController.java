package org.example.springloginregistroactivmb.ui.controllers;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.example.springloginregistroactivmb.domain.services.AlbumService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.EDIT_ALBUM)
public class EditAlbumController {
    private final AlbumService albumService;

    public EditAlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping
    public String updateAlbum(@RequestParam int id,
                            @RequestParam String name,
                            @RequestParam double price,
                            @RequestParam String gender) {

        Album album = new Album(name, gender, price);
        album.setId(id);
        albumService.update(album);

        return Constants.UPDATED_ALBUM;
    }
}
