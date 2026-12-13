package org.example.springloginregistroactivmb.domain.services;

import org.example.springloginregistroactivmb.dao.repositories.imp.AlbumRepository;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AlbumService {
    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    @Transactional
    public List<Album> getAll() {
        return albumRepository.getAll();
    }

    @Transactional
    public List<Album> getAlbumsByUser(String username) {
        return albumRepository.getAlbumsByUser(username);
    }

    @Transactional
    public Album getAlbumById(int id) {
        return albumRepository.getAlbumById(id);
    }

    @Transactional
    public void save(Album album) {
        albumRepository.save(album);
    }

    @Transactional
    public boolean delete(int id) {
       return albumRepository.delete(id);
    }

    @Transactional
    public void update(Album album) {
        albumRepository.update(album);
    }
}
