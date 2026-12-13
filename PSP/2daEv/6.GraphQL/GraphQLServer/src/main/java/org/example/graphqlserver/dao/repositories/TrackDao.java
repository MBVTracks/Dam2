package org.example.graphqlserver.dao.repositories;

import org.example.graphqlserver.domain.model.Track;
import java.util.List;

public interface TrackDao {
    List<Track> getTracksByAlbumId(int albumId);
    Track getTrackById(int trackId);
    Track save(Track track);
    Track updateTrack(Track track);
    boolean delete(int id);
}
