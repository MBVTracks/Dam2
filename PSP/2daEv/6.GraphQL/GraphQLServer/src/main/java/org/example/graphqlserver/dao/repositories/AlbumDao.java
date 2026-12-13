package org.example.graphqlserver.dao.repositories;

import org.example.graphqlserver.domain.model.Album;
import java.util.List;

public interface AlbumDao {
    List<Album> getAll();
    Album getAlbumById(int id);
    Album save(Album album);
    boolean delete(int id);
    Album update(Album album);
}
