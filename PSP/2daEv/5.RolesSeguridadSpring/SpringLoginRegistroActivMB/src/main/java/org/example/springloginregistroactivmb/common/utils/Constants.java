package org.example.springloginregistroactivmb.common.utils;

public class Constants {
    public Constants() {
    }

    //Repositories.
    public static final String USERNAME = "username";
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String CODE = "code";

    //MailComponent.
    public static final String ERROR_SEND_MAIL = "Error to send mail to: ";

    //UserService.
    public static final String USER_NOT_FOUND = "User not found!";
    public static final String USER_EXIST = "User already exist!";
    public static final String FIELDS_REQUIRED = "All fields are required!";

    //Filters.
    public static final String LOGIN = "/login";
    public static final String REGISTER = "/register";
    public static final String ACTIVATION = "/activation";
    public static final String LOGOUT = "/logout";
    public static final String USERS = "/users";
    public static final String ME = "/me";
    public static final String AUTHORIZATION = "Authorization";
    public static final String BEARER = "Bearer ";
    public static final String LOGIN_CAPS = "LOGIN";

    //Security.
    public static final String HASH_SHA_512 = "SHA-512";
    public static final String ENCRYPTION_AES = "AES";

    //Controllers.
    public static final String ADD_ALBUM_CONT = "/add_album";
    public static final String EDIT_ALBUM = "/edit_album";
    public static final String HOME = "/home";
    public static final String HOME_ALBUMS = "/albums";
    public static final String HOME_ALBUMS_USER = "/albums/user";
    public static final String CONGRATULATIONS_REGISTER = "Congratulations ";
    public static final String ADD_ALBUM = "Album added successfully!";
    public static final String UPDATED_ALBUM = "Album updated successfully!";
    public static final String DELETE_ALBUM = "Album deleted successfully!";
    public static final String EMAIL_VERIFICATION = "email verification.";
    public static final String REGISTER_COMPLETE = "Register complete";
    public static final String ACTIVATE_1 = "<html><a href=\"http://localhost:8080/activation?code=";
    public static final String ACTIVATE_2 = "\">Active account.</a><html>";

    //Roles.
    public static final String ADMIN = "ADMIN";
    public static final String USER = "USER";
}
