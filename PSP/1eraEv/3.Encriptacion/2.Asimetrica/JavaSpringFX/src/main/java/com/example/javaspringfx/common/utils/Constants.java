package com.example.javaspringfx.common.utils;

public class Constants {

    private Constants() {
    }

    //User.
    public static final String USER = "Usuario ";

    //Log.
    public static final String USUARIO_REGISTRADO = " registrado correctamente.";
    public static final String USUARIO_REGISTRO_ERROR = "Error al registrar usuario. El nombre o contraseña ya existe.";
    public static final String USER_NOT_FOUND = "Usuario no encontrado.";

    //Log.
    public static final String LOGIN_SUCCESS = "Bienvenido ";
    public static final String LOGIN_ERROR = "Usuario o contraseña incorrecta.";

    //CreateGroup.
    public static final String CREATE_GROUP_1 = "Grupo ";
    public static final String CREATE_GROUP_2 = " creado correctamente.";
    public static final String CREATE_GROUP_ERROR = "Error al crear grupo, intentalo de nuevo.";
    public static final String CREATE_GROUP_ERROR_SESION = "Para crear un grupo primero debes iniciar sesión!";

    //EnterGroup.
    public static final String ENTER_GROUP = " añadido a grupo ";
    public static final String ENTER_GROUP_ERROR = "Error al añadir usuario al grupo.";
    public static final String ENTER_GROUP_ERROR_SESION = "Para entrar en un grupo primero debes iniciar sesión!";

    //AddMessagesGroup.
    public static final String MESSAGE_SUCCESS = "Mensaje enviado.";
    public static final String MESSAGE_ERROR_SESION = "Para enviar un mensaje primero debes iniciar sesión!";

    //AddUserToGroup.
    public static final String ADD_USER_TO_GROUP_ERROR_SESION = "Para añadir un usuario primero debes iniciar sesión!";

    //GroupError.
    public static final String GROUP_ERROR = "Grupo/s no encontrado/s.";
    public static final String GROUP_ERROR_ADMIN = "Para añadir a un nuevo usuario debes ser el administrador del grupo.";
    public static final String GROUP_ERROR_MENSAJE = "Selecciona un grupo primero.";
    public static final String GROUP_ALREADY_EXIST = "El grupo ya existe.";

    //MessageError.
    public static final String MESSAGE_SEND_ERROR = "Error al enviar mensaje.";
    public static final String MESSAGE_NOT_FOUND = "Mensaje/s no encontrado/s.";

    //Properties.
    public static final String PROPERTIES = "application.properties";

    //JsonPaths.
    public static final String JSON_USER = "pathJsonUsers";
    public static final String JSON_GROUP = "pathJsonGroups";
    public static final String JSON_MESSAGE = "pathJsonMessages";

    //AESEncrypt.
    public static final String SECRET_KEY_FACTORY_ALGO = "PBKDF2WithHmacSHA256";
    public static final String SECRET_KEY_SPEC_ALGO = "AES";
    public static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";
}
