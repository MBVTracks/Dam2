package org.example.graphqlserver.dao.repositories.imp;

import jakarta.persistence.EntityManager;
import lombok.extern.log4j.Log4j2;
import org.example.graphqlserver.common.utils.Constants;
import org.example.graphqlserver.common.utils.JPAQueries;
import org.example.graphqlserver.dao.repositories.AlbumDao;
import org.example.graphqlserver.domain.model.Album;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import java.util.List;

@Log4j2
@Component
@Repository
public class AlbumRepository implements AlbumDao {
    private final EntityManager entityManager;

    public AlbumRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Album> getAll() {
        return entityManager.createQuery(JPAQueries.GET_ALL, Album.class)
                .getResultList();
    }

    @Override
    public Album getAlbumById(int id) {
        return entityManager.createQuery(JPAQueries.GET_ALBUM_BY_ID, Album.class)
                .setParameter(Constants.ID, id)
                .getSingleResultOrNull();
    }

    @Override
    public Album save(Album album) {
        entityManager.persist(album);
        return album;
    }

    @Override
    public boolean delete(int id) {
        Album album = entityManager.find(Album.class, id);

        if (album != null) {
            entityManager.remove(album);
            return true;
        }
        return false;
    }

    @Override
    public Album update(Album album) {
        return entityManager.merge(album);
    }
}
