package org.example.domain.service;

import org.example.dao.imp.AlbumRepository;
import org.example.domain.model.Album;
import java.util.List;

public class AlbumService {
    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    public List<Album> getAll() {
        return albumRepository.getAll();
    }

    public Album getAlbumById(int id) {
        return albumRepository.getAlbumById(id);
    }

    public void save(Album album) {
        albumRepository.save(album);
    }

    public void delete(int id) {
        albumRepository.delete(id);
    }

    public void update(Album album) {
        albumRepository.update(album);
    }
}
