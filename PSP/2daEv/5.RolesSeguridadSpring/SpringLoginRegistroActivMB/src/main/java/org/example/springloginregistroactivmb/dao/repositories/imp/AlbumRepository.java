package org.example.springloginregistroactivmb.dao.repositories.imp;

import jakarta.persistence.EntityManager;
import lombok.extern.log4j.Log4j2;
import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.common.utils.QueriesSQL;
import org.example.springloginregistroactivmb.dao.repositories.AlbumDao;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import java.util.List;

@Log4j2
@Component
@Repository
public class AlbumRepository implements AlbumDao {
    private final EntityManager em;

    public AlbumRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Album> getAll() {
        return em.createQuery(QueriesSQL.GET_ALL, Album.class)
                .getResultList();
    }

    @Override
    public List<Album> getAlbumsByUser(String username) {
        return em.createQuery(QueriesSQL.GET_ALBUMS_BY_USER, Album.class)
                .setParameter(Constants.USERNAME, username)
                .getResultList();
    }

    @Override
    public Album getAlbumById(int id) {
        return em.createQuery(QueriesSQL.GET_ALBUM_BY_ID, Album.class)
                .setParameter(Constants.ID, id)
                .getSingleResultOrNull();
    }

    @Override
    public void save(Album album) {
        em.persist(album);
    }

    @Override
    public boolean delete(int id) {
        Album album = em.find(Album.class, id);
        if (album != null) {
            em.remove(album);
            return true;
        }

        return false;
    }

    @Override
    public Album update(Album album) {
        return em.merge(album);
    }
}
