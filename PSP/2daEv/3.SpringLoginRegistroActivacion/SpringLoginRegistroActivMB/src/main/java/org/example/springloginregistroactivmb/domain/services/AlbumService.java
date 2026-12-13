package org.example.springloginregistroactivmb.domain.services;

import org.example.springloginregistroactivmb.dao.imp.AlbumRepository;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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

    public boolean delete(int id) {
       return albumRepository.delete(id);
    }

    public void update(Album album) {
        albumRepository.update(album);
    }
}
