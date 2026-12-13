package org.example.graphqlserver.ui.controllers;

import org.example.graphqlserver.domain.model.Album;
import org.example.graphqlserver.domain.services.AlbumService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class AlbumController {
    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @QueryMapping
    public List<Album> getAlbums() {
        return albumService.getAlbums();
    }

    @QueryMapping
    public Album getAlbumById(@Argument int id) {
        return albumService.getAlbumById(id);
    }

    @MutationMapping
    public Album addAlbum(@Argument Album album) {
        albumService.save(album);
        return album;
    }

    @MutationMapping
    public boolean deleteAlbum(@Argument int id) {
        return albumService.delete(id);
    }

    @MutationMapping
    public Album updateAlbum(@Argument Album album) {
        return albumService.update(album);
    }
}
