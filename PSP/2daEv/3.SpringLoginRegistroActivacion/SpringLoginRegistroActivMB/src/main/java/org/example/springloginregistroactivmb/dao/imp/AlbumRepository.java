package org.example.springloginregistroactivmb.dao.imp;

import org.example.springloginregistroactivmb.dao.AlbumDao;
import org.example.springloginregistroactivmb.domain.model.Album;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class AlbumRepository implements AlbumDao {
    private static final List<Album> albums = new ArrayList<>();

    public AlbumRepository() {
        if (albums.isEmpty()) {
            albums.add(new Album("Octane", "Trap", 19.99));
            albums.add(new Album("Don't Be Dump", "Experimental Hip-Hop" ,15.99));
            albums.add(new Album("The Fall-Off", "Hip-Hop" ,26.99));
            albums.add(new Album("Iceman", "Hip-Hop", 19.99));
            albums.add(new Album("Bully", "Alternative Hip-Hop", 29.99));
            albums.add(new Album("What Happened to the Streets?", "Trap", 14.99));
            albums.add(new Album("Casino","Alternative Hip-Hop", 19.99));
        }
    }

    @Override
    public List<Album> getAll() {
        return albums;
    }

    @Override
    public Album getAlbumById(int id) {
        return albums.stream().filter(
                        album -> album.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean save(Album album) {
        albums.add(album);
        return true;
    }

    @Override
    public boolean delete(int id) {
        return albums.removeIf(album -> album.getId() == id);
    }

    @Override
    public Album update(Album album) {
        Album a = getAlbumById(album.getId());

        if (a != null) {
            a.setName(album.getName());
            a.setGender(album.getGender());
            a.setPrice(album.getPrice());
        }

        return a;
    }
}
