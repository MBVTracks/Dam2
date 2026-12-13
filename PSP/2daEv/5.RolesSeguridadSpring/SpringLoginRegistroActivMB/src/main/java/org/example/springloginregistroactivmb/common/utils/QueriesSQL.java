package org.example.springloginregistroactivmb.common.utils;

public class QueriesSQL {
    public QueriesSQL() {
    }

    //AlbumRepository.
    public static final String GET_ALL = "FROM Album";
    public static final String GET_ALBUMS_BY_USER = "FROM Album a WHERE a.user.username = :username";
    public static final String GET_ALBUM_BY_ID = "FROM Album a WHERE a.id = : id";

    //RoleRepository.
    public static final String GET_ROLE_BY_NAME = "FROM Role WHERE name = : name";

    //UserRepository.
    public static final String GET_USER_BY_NAME = "FROM User u WHERE u.username = :name";
    public static final String GET_USER_BY_CODE = "FROM User u WHERE u.code = :code";

}
