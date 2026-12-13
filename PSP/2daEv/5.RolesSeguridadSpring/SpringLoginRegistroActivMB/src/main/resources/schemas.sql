USE spring_jwt;

DROP TABLE IF EXISTS USERS_ROLES;
DROP TABLE IF EXISTS ALBUMS;
DROP TABLE IF EXISTS USERS;
DROP TABLE IF EXISTS ROLES;

CREATE TABLE USERS(
    user_id INT PRIMARY KEY auto_increment,
    user_name VARCHAR(100) NOT NULL UNIQUE,
    user_password VARCHAR(255) NOT NULL,
    user_mail VARCHAR(100) NOT NULL UNIQUE,
    user_activate BOOLEAN NOT NULL,
    user_code VARCHAR(200)
);

CREATE TABLE ROLES(
    role_id INT PRIMARY KEY auto_increment,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE USERS_ROLES(
    user_id INT,
    role_id INT,

    PRIMARY KEY (user_id, role_id),

    CONSTRAINT fk_users_roles
        FOREIGN KEY (role_id)
            REFERENCES ROLES (role_id)
                ON DELETE CASCADE
                ON UPDATE CASCADE,

    CONSTRAINT fk_roles_users
        FOREIGN KEY (user_id)
            REFERENCES USERS (user_id)
                ON DELETE CASCADE
);

CREATE TABLE ALBUMS(
    album_id INT PRIMARY KEY auto_increment,
    album_name VARCHAR(100) NOT NULL,
    album_genre VARCHAR(100) NOT NULL,
    album_price DOUBLE NOT NULL,

    user_id INT NOT NULL,

    CONSTRAINT fk_albums_users
        FOREIGN KEY (user_id)
            REFERENCES USERS (user_id)
                   ON DELETE CASCADE
                   ON UPDATE CASCADE
);
