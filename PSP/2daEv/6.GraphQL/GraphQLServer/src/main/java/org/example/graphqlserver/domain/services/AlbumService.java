package org.example.graphqlserver.domain.services;

import jakarta.persistence.EntityNotFoundException;
import org.example.graphqlserver.common.utils.Constants;
import org.example.graphqlserver.dao.repositories.imp.AlbumRepository;
import org.example.graphqlserver.domain.model.Album;
import org.example.graphqlserver.errors.FilledFieldsException;
import org.example.graphqlserver.errors.NotFoundException;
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
    public List<Album> getAlbums() {
        return albumRepository.getAll();
    }

    @Transactional
    public Album getAlbumById(int id) {
        Album album = albumRepository.getAlbumById(id);

        if (album == null)
            throw new NotFoundException(Constants.ALBUM_NOT_FOUND);

        return album;
    }

    @Transactional
    public Album save(Album album) {
        if (album == null)
            throw new NotFoundException(Constants.ALBUM_NOT_FOUND);

        albumRepository.save(album);

        return album;
    }

    @Transactional
    public boolean delete(int id) {
        return albumRepository.delete(id);
    }

    @Transactional
    public Album update(Album album) {
        Album exitedAlbum = albumRepository.getAlbumById(album.getId());

        if (exitedAlbum == null) {
            throw new EntityNotFoundException(Constants.ALBUM_NOT_FOUND);
        }

        if (album.getName() == null || album.getName().isBlank()  ||
                album.getGenre() == null || album.getGenre().isBlank() ||
                album.getPrice() < 0)
            throw new FilledFieldsException(Constants.FIELDS_REQUIRED);

        exitedAlbum.setName(album.getName());
        exitedAlbum.setGenre(album.getGenre());
        exitedAlbum.setPrice(album.getPrice());

        return albumRepository.update(exitedAlbum);
    }
}
