package org.example.springloginregistroactivmb.common.utils;

public class Constants {

    public Constants() {
    }

    //MailComponent.
    public static final String ERROR_SEND_MAIL = "Error to send mail to: ";

    //UserService.
    public static final String USER_NOT_FOUND = "User not found!";
    public static final String INCORRECT_PASSWORD = "Incorrect password!";
    public static final String USER_NOT_ACTIVATED = "User not activated!";
    public static final String USER_EXIST = "User already exist!";
    public static final String FIELDS_REQUIRED = "All fields are required!";

    //Filters.
    public static final String JWT = "JWT";
    public static final String SESSION_FILTER = "SessionFilter";
    public static final String LOGIN = "LOGIN";
    public static final String LOGIN2 = "/login";
    public static final String REGISTER = "/register";
    public static final String ACTIVATION = "/activation";
    public static final String UNAUTHORIZED = "Unauthorized.";

    //Controllers.
    public static final String ADD_ALBUM_CONT = "/add_album";
    public static final String EDIT_ALBUM = "/edit_album";
    public static final String HOME = "/home";
    public static final String CONGRATULATIONS_REGISTER = "Congratulations ";
    public static final String ADD_ALBUM = "Album added successfully!";
    public static final String UPDATED_ALBUM = "Album updated successfully!";
    public static final String DELETE_ALBUM = "Album deleted successfully!";
    public static final String EMAIL_VERIFICATION = "email verification.";
    public static final String REGISTER_COMPLETE = "Register complete";
    public static final String ACTIVATE_1 = "<html><a href=\"http://localhost:8080/activation?code=";
    public static final String ACTIVATE_2 = "\">Active account.</a><html>";
}
