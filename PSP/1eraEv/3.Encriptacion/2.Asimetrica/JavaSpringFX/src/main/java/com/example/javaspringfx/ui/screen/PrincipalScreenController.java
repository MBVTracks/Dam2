package com.example.javaspringfx.ui.screen;

import com.example.javaspringfx.common.utils.Constants;
import com.example.javaspringfx.domain.errors.ErrorApp;
import com.example.javaspringfx.domain.errors.ErrorAppDatesNoValid;
import com.example.javaspringfx.domain.model.Group;
import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.service.GroupService;
import com.example.javaspringfx.domain.service.MessageService;
import com.example.javaspringfx.domain.service.UserService;
import com.example.javaspringfx.domain.usecases.CreateMessageUseCase;
import com.example.javaspringfx.domain.usecases.LoginUseCase;
import io.vavr.control.Either;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import lombok.Data;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Component
public class PrincipalScreenController {
    private User user;
    private Group group;
    private Message message;
    private final UserService userService;
    private final GroupService groupService;
    private final MessageService messageService;
    private final LoginUseCase loginUseCase;
    private final CreateMessageUseCase createMessageUseCase;

    public PrincipalScreenController(UserService userService, GroupService groupService, MessageService messageService, LoginUseCase loginUseCase, CreateMessageUseCase createMessageUseCase) {
        this.userService = userService;
        this.groupService = groupService;
        this.messageService = messageService;
        this.loginUseCase = loginUseCase;
        this.createMessageUseCase = createMessageUseCase;
    }

    @FXML
    private Label messageScreen;
    @FXML
    private AnchorPane pane;

    //registroUser.
    @FXML
    private TextField userRegister;
    @FXML
    private TextField passwordRegister;
    @FXML
    private Button register;

    //loginUser.
    @FXML
    private TextField userLog;
    @FXML
    private TextField passwordLog;
    @FXML
    private Button login;

    //crearGrupo.
    @FXML
    private TextField createGroupName;
    @FXML
    private TextField createGroupPassword;
    @FXML
    private RadioButton publicGroup;
    @FXML
    private RadioButton privateGroup;
    @FXML
    private Button createGroup;
    @FXML
    private ToggleGroup groupPrivacy;

    //entrarGrupo.
    @FXML
    private TextField addGroupName;
    @FXML
    private TextField addGroupPassword;
    @FXML
    private Button addGroup;

    //mostrarGrupo.
    @FXML
    private ListView<Group> groupsByUser;

    //enviarMensaje.
    @FXML
    private TextField createMessage;
    @FXML
    private Button addMessage;

    //mostrarMensajes.
    @FXML
    private ListView<Message> messagesByGroup;

    //addUserToGroup.
    @FXML
    private TextField addUserToGroupName;
    @FXML
    private Button addUserToGroup;

    @FXML
    public void initialize(){
        groupPrivacy = new ToggleGroup();
        publicGroup.setSelected(true);
        publicGroup.setToggleGroup(groupPrivacy);
        privateGroup.setToggleGroup(groupPrivacy);

        groupsByUser.setOnMouseClicked(mouseEvent -> printMessagesByGroup());
    }

    @FXML
    public void userRegister() {
        user = new User(userRegister.getText(), passwordRegister.getText());
        userService.register(user)
                .peek(u -> {
                    messageScreen.setText(Constants.USER + user.getName() + Constants.USUARIO_REGISTRADO);
                    userRegister.clear();
                    passwordRegister.clear();
                })
                .peekLeft(this::showErrors);
    }

    @FXML
    public void login() {
        String username = userLog.getText();
        String password = passwordLog.getText();

        user = new User(username, password);
        pane.setCursor(javafx.scene.Cursor.WAIT);

        loginUseCase.userLoginAsync(user)
                .thenRunAsync(() -> {
                    Platform.runLater(() -> {
                        userService.login(user)
                                .peek(u -> {
                                    user = u;
                                    messageScreen.setText(Constants.LOGIN_SUCCESS + u.getName());
                                    printGroupsByUser();
                                })
                                .peekLeft(this::showErrors);
                        pane.setCursor(Cursor.DEFAULT);
                    });

                })
                .exceptionally((throwable) -> {
                    Platform.runLater(() -> {
                        messageScreen.setText("Error.");
                        pane.setCursor(Cursor.DEFAULT);
                    });
                    return null;
                });
        Platform.runLater(() -> {
            userLog.clear();
            passwordLog.clear();
            messagesByGroup.getItems().clear();
        });
    }

    @FXML
    public void createGroup() {
        List<User> users = new ArrayList<>();
        boolean isPublic = publicGroup.isSelected();
        String grupoName = createGroupName.getText();
        String groupPassword = createGroupPassword.getText();

        if (user != null){
            user.setAdmin(true);
            users.add(user);
            group = new Group(grupoName, groupPassword, user, users, isPublic);

            groupService.createGroup(group, user)
                    .peek(g -> {
                        messageScreen.setText(Constants.CREATE_GROUP_1 + group.getName() + Constants.CREATE_GROUP_2);
                        printGroupsByUser();
                    })
                    .peekLeft(this::showErrors);
        } else
            messageScreen.setText(Constants.CREATE_GROUP_ERROR_SESION);

        createGroupName.clear();
        createGroupPassword.clear();
    }

    @FXML
    public void enterToGroup() {
        if (user != null){
            String groupName = addGroupName.getText();
            String groupPassword = addGroupPassword.getText();

            groupService.enterToGroup(groupName, groupPassword, user)
                    .peek(g -> {
                        messageScreen.setText(Constants.USER + user.getName() + Constants.ENTER_GROUP + addGroupName.getText() + ".");
                        printGroupsByUser();
                    })
                    .peekLeft(this::showErrors);
        } else {
            messageScreen.setText(Constants.ENTER_GROUP_ERROR_SESION);
        }

        addGroupName.clear();
        addGroupPassword.clear();
    }

    public void printGroupsByUser(){
        groupsByUser.getItems().clear();
        Either<ErrorApp, List<Group>> result = groupService.getGroupsByUser(user);

        if (result.isRight() && user != null)
            groupsByUser.getItems().addAll(result.get());
        else
            messageScreen.setText("Error al cargar grupos " + result.getLeft());
    }

    @FXML
    public void addMessageToGroup() {
        if (user != null){
            Group selectedGroup = groupsByUser.getSelectionModel().getSelectedItem();

            if (selectedGroup != null){
                groupService.getGroupByName(selectedGroup.getName())
                        .peek(g -> {
                            message = new Message(createMessage.getText(), user, g, LocalDateTime.now());
                            pane.setCursor(javafx.scene.Cursor.WAIT);

                            createMessageUseCase.createMessageAsync(message)
                                    .thenRunAsync(() -> Platform.runLater(() -> {
                                        messageScreen.setText(Constants.MESSAGE_SUCCESS);
                                        printMessagesByGroup();
                                        pane.setCursor(Cursor.DEFAULT);
                            }))
                                    .exceptionally(ex -> {
                                        Platform.runLater(() -> {
                                            messageScreen.setText("Error al enviar mensaje: " + ex.getMessage());
                                            pane.setCursor(Cursor.DEFAULT);
                                        });
                                        return null;
                                    });
                        })
                        .peekLeft(this::showErrors);
            }
        } else
            messageScreen.setText(Constants.MESSAGE_ERROR_SESION);
        createMessage.clear();
    }

    private void printMessagesByGroup(){
        messagesByGroup.getItems().clear();
        if (user != null){
            Group selectedGroup = groupsByUser.getSelectionModel().getSelectedItem();

            if (selectedGroup != null){
                messageService.getMessages(selectedGroup.getName(), user)
                        .peek(m -> messagesByGroup.getItems().addAll(m))
                        .peekLeft(e -> messageScreen.setText("Error al cargar mensaje(s) " + e));
            } else {
                messageScreen.setText(Constants.GROUP_ERROR);
            }
        } else
            messageScreen.setText("Debes iniciar sesión primero.");
    }

    public void addUserToGroup() {
        if (user != null){
            user.setAdmin(true);
            String userAddName = addUserToGroupName.getText();
            Group selectedGroup = groupsByUser.getSelectionModel().getSelectedItem();

            if (selectedGroup == null) {
                messageScreen.setText(Constants.GROUP_ERROR_MENSAJE);
                return;
            }
            selectedGroup.setAdmin(user);

            if (user.getName().equals(selectedGroup.getAdmin().getName())) {
                if (user.isAdmin() && !userAddName.isEmpty()){
                    userService.getUserByName(userAddName)
                            .peek(u -> {
                                groupService.addUserToGroup(selectedGroup, u);
                                messageScreen.setText(Constants.USER + u.getName() + Constants.ENTER_GROUP + selectedGroup.getName());
                            })
                            .peekLeft(this::showErrors);
                }
            } else
                messageScreen.setText(Constants.GROUP_ERROR_ADMIN);
        } else
            messageScreen.setText(Constants.ADD_USER_TO_GROUP_ERROR_SESION);

        addUserToGroupName.clear();
    }

    private void showErrors(ErrorApp errorApp){
        String messageError = "";

        if (errorApp instanceof ErrorAppDatesNoValid e) {
            messageError = e.message();
        }

        user = null;
        messageScreen.setText(messageError);
    }
}
