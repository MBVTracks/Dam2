package org.example.graphqlserver.common.utils;

public class JPAQueries {
    public JPAQueries() {
    }

    //AlbumRepository.
    public static final String GET_ALL = "FROM Album";
    public static final String GET_ALBUM_BY_ID = "FROM Album a WHERE a.id = : id";

    //FormatRepository.
    public static final String GET_FORMAT_BY_ALBUM_ID = "SELECT f FROM Format f INNER JOIN Album a ON f.id = a.format.id WHERE a.id = :id";

    //TrackRepository.
    public static final String GET_TRACKS_BY_ALBUM_ID = "SELECT t FROM Album a JOIN a.trackList t WHERE a.id = :id";
    public static final String GET_TRACK_BY_ID = "FROM Track t WHERE t.id = : id";
}
