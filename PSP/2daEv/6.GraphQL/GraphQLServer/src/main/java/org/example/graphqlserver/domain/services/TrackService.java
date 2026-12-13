package org.example.graphqlserver.domain.services;

import org.example.graphqlserver.common.utils.Constants;
import org.example.graphqlserver.dao.repositories.imp.AlbumRepository;
import org.example.graphqlserver.dao.repositories.imp.TrackRepository;
import org.example.graphqlserver.domain.model.Album;
import org.example.graphqlserver.domain.model.Track;
import org.example.graphqlserver.errors.FilledFieldsException;
import org.example.graphqlserver.errors.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TrackService {
    private final TrackRepository trackRepository;
    private final AlbumRepository albumRepository;

    public TrackService(TrackRepository trackRepository, AlbumRepository albumRepository) {
        this.trackRepository = trackRepository;
        this.albumRepository = albumRepository;
    }

    @Transactional
    public List<Track> getTracksByAlbumId(int id) {
        return trackRepository.getTracksByAlbumId(id);
    }

    @Transactional
    public Track getTrackById(int id) {
        Track track = trackRepository.getTrackById(id);

        if (track == null) {
            throw new NotFoundException(Constants.TRACK_NOT_FOUND);
        }

        return trackRepository.getTrackById(id);
    }

    @Transactional
    public Track save(Track track, int idAlbum) {
        if (track.getTitle() == null || track.getTitle().isBlank() ||
        track.getDuration() <= 0)
            throw new FilledFieldsException(Constants.FIELDS_REQUIRED);

        Album album = albumRepository.getAlbumById(idAlbum);

        track.setAlbum(album);
        return trackRepository.save(track);
    }

    @Transactional
    public Track updateTrack(Track track) {
        Track trackExisted = trackRepository.getTrackById(track.getId());

        if (trackExisted == null) {
            throw new NotFoundException(Constants.TRACK_NOT_FOUND);
        }

        trackExisted.setTitle(track.getTitle());
        trackExisted.setDuration(track.getDuration());
        trackExisted.setSingle(track.isSingle());
        return trackRepository.updateTrack(trackExisted);
    }

    @Transactional
    public boolean delete(int id) {
        return trackRepository.delete(id);
    }
}
