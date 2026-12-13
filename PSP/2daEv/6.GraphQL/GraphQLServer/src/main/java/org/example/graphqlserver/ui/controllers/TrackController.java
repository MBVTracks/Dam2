package org.example.graphqlserver.ui.controllers;

import org.example.graphqlserver.domain.model.Album;
import org.example.graphqlserver.domain.model.Track;
import org.example.graphqlserver.domain.services.TrackService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class TrackController {
    private final TrackService trackService;

    public TrackController(TrackService trackService) {
        this.trackService = trackService;
    }

    @QueryMapping
    public List<Track> getTracksByAlbumId(@Argument int id) {
        return trackService.getTracksByAlbumId(id);
    }

    @SchemaMapping(typeName = "Album", field = "tracks")
    public List<Track> getTracks(Album album) {
        return trackService.getTracksByAlbumId(album.getId());
    }

    @QueryMapping
    public Track getTrackById(@Argument int id) {
        return trackService.getTrackById(id);
    }

    @MutationMapping
    public Track addTrack(@Argument Track track, @Argument int idAlbum) {
        return trackService.save(track, idAlbum);
    }

    @MutationMapping
    public Track updateTrack(@Argument Track track) {
        return trackService.updateTrack(track);
    }

    @MutationMapping
    public boolean deleteTrack(@Argument int id) {
        return trackService.delete(id);
    }
}
