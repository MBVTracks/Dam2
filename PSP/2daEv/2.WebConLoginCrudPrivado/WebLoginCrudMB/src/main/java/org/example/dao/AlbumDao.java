package org.example.dao;

import org.example.domain.model.Album;
import java.util.List;

public interface AlbumDao {
    List<Album> getAll();
    Album getAlbumById(int id);
    boolean save(Album album);
    boolean delete(int id);
    Album update(Album album);
}
