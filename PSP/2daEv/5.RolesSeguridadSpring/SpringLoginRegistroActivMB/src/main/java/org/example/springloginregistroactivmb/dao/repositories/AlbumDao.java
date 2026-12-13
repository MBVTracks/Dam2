package org.example.springloginregistroactivmb.dao.repositories;

import org.example.springloginregistroactivmb.domain.model.Album;
import java.util.List;

public interface AlbumDao {
    List<Album> getAll();
    List<Album> getAlbumsByUser(String username);
    Album getAlbumById(int id);
    void save(Album album);
    boolean delete(int id);
    Album update(Album album);
}
