package org.example.graphqlserver.dao.repositories.imp;

import jakarta.persistence.EntityManager;
import lombok.extern.log4j.Log4j2;
import org.example.graphqlserver.common.utils.Constants;
import org.example.graphqlserver.common.utils.JPAQueries;
import org.example.graphqlserver.dao.repositories.TrackDao;
import org.example.graphqlserver.domain.model.Track;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import java.util.List;

@Log4j2
@Component
@Repository
public class TrackRepository implements TrackDao {
    private final EntityManager entityManager;

    public TrackRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Track> getTracksByAlbumId(int albumId) {
        return entityManager.createQuery(JPAQueries.GET_TRACKS_BY_ALBUM_ID, Track.class)
                .setParameter(Constants.ID, albumId)
                .getResultList();
    }

    @Override
    public Track getTrackById(int trackId) {
        return entityManager.createQuery(JPAQueries.GET_TRACK_BY_ID, Track.class)
                .setParameter(Constants.ID, trackId)
                .getSingleResultOrNull();
    }

    @Override
    public Track save(Track track) {
        entityManager.persist(track);
        return track;
    }

    @Override
    public Track updateTrack(Track track) {
        return entityManager.merge(track);
    }

    @Override
    public boolean delete(int id) {
        Track track = entityManager.find(Track.class, id);

        if (track != null) {
            entityManager.remove(track);
            return true;
        }

        return false;
    }
}
