USE music_catalog;

DROP TABLE IF EXISTS TRACKS;
DROP TABLE IF EXISTS ALBUMS;
DROP TABLE IF EXISTS FORMATS;

CREATE TABLE FORMATS(
                        format_id INT PRIMARY KEY auto_increment,
                        type VARCHAR(50) NOT NULL,
                        edition VARCHAR(50) NOT NULL,
                        release_date DATE,
                        available BOOLEAN NOT NULL
);

CREATE TABLE ALBUMS(
                       album_id INT PRIMARY KEY auto_increment,
                       name VARCHAR(50) NOT NULL,
                       genre VARCHAR(20) NOT NULL,
                       price DECIMAL(8,2) NOT NULL,

                       format_id INT NOT NULL UNIQUE,

                       CONSTRAINT fk_albums_formats
                           FOREIGN KEY (format_id)
                               REFERENCES FORMATS (format_id)
                               ON DELETE CASCADE
                               ON UPDATE CASCADE
);

CREATE TABLE TRACKS(
                       track_id INT PRIMARY KEY auto_increment,
                       title VARCHAR(50) NOT NULL,
                       duration INT NOT NULL,
                       is_single BOOLEAN NOT NULL,

                       album_id INT NOT NULL,

                       CONSTRAINT fk_tracks_albums
                           FOREIGN KEY(album_id)
                               REFERENCES ALBUMS(album_id)
                               ON DELETE CASCADE
                               ON UPDATE CASCADE
);