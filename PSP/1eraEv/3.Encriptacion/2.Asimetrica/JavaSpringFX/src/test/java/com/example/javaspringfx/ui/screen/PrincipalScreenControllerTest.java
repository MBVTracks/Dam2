package com.example.javaspringfx.ui.screen;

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
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@ExtendWith(ApplicationExtension.class)
class PrincipalScreenControllerTest {

    UserService userService;
    GroupService groupService;
    MessageService messageService;
    LoginUseCase loginUseCase;
    CreateMessageUseCase createMessageUseCase;
    PrincipalScreenController principalScreenController;

    @Start
    public void start(Stage stage) throws IOException {

        userService = mock(UserService.class);
        groupService = mock(GroupService.class);
        messageService = mock(MessageService.class);
        loginUseCase = mock(LoginUseCase.class);
        createMessageUseCase = mock(CreateMessageUseCase.class);

        principalScreenController = new PrincipalScreenController(userService, groupService, messageService, loginUseCase, createMessageUseCase);

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainScreen.fxml"));
        fxmlLoader.setController(principalScreenController);

        Parent fxmlParent = fxmlLoader.load();
        stage.setScene(new Scene(fxmlParent));
        stage.show();
    }

    @Test
    void initialize(FxRobot robot) {
        principalScreenController.initialize();

        assertNotNull(principalScreenController.getGroupPrivacy());

        assertEquals(principalScreenController.getGroupPrivacy(), principalScreenController.getPublicGroup().getToggleGroup());
        assertEquals(principalScreenController.getGroupPrivacy(), principalScreenController.getPrivateGroup().getToggleGroup());

        assertTrue(principalScreenController.getPublicGroup().isSelected());

        robot.clickOn(principalScreenController.getGroupsByUser());
    }

    @Test
    void userRegister(FxRobot robot) {
        //Given
        robot.clickOn("#userRegister");
        robot.write("user1");

        robot.clickOn("#passwordRegister");
        robot.write("quevedo2dam");

        when(userService.register(argThat(user -> user.getName().equals("user1")))).thenReturn(Either.right(true));

        //When
        robot.clickOn("#register");

        //Then
        verify(userService).register(any());
    }

    @Test
    void login_success(FxRobot robot) {
        //Given
        robot.clickOn("#userLog");
        robot.write("user1");

        robot.clickOn("#passwordLog");
        robot.write("quevedo2dam");

        when(loginUseCase.userLoginAsync(any()))
                .thenReturn(CompletableFuture.completedFuture("Success"));
        when(userService.login(any()))
                .thenReturn(Either.right(new User("user1", "quevedo2dam")));
        when(groupService.getGroupsByUser(any()))
                .thenReturn(Either.right(List.of()));

        //When
        robot.clickOn("#login");

        //Then
        verify(loginUseCase, timeout(1000)).userLoginAsync(any());
        verify(userService, timeout(1000)).login(any());
        verify(groupService, timeout(1000)).getGroupsByUser(any());
    }

    @Test
    void login_fail(FxRobot robot){
        //Given
        robot.clickOn("#userLog");
        robot.write("user2");

        robot.clickOn("#passwordLog");
        robot.write("halloffame");

        when(loginUseCase.userLoginAsync(any()))
                .thenReturn(CompletableFuture.completedFuture("Error."));
        when(userService.login(any()))
                .thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no encontrado.")));

        //When
        robot.clickOn("#login");

        //Then
        verify(loginUseCase, timeout(1000)).userLoginAsync(any());
        verify(userService, timeout(1000)).login(any());
    }

    @Test
    void createGroup_success(FxRobot robot) {
        //Given
        login_success(robot);

        robot.clickOn("#createGroupName");
        robot.write("2dam");

        robot.clickOn("#createGroupPassword");
        robot.write("quevedo2dam");

        when(groupService.createGroup(any(), any()))
                .thenReturn(Either.right(true));

        //When
        robot.clickOn("#createGroup");

        //Then
        verify(groupService).createGroup(any(), any());
        assertThat(robot.lookup("#messageScreen")
                .queryLabeled()
                .getText())
                .contains("Grupo 2dam creado correctamente.");
    }

    @Test
    void createGroup_fail(FxRobot robot){
        //Given
        robot.clickOn("#createGroupName");
        robot.write("losMuchachones");

        robot.clickOn("#createGroupPassword");
        robot.write("cochesdeportivos");

        //When
        robot.clickOn("#createGroup");

        //Then
        assertThat(robot.lookup("#messageScreen")
                .queryLabeled()
                .getText()
                .contains("Para crear un grupo primero debes iniciar sesión!"));
    }

    @Test
    void enterToGroup_success(FxRobot robot) {
        //Given
        login_success(robot);

        robot.clickOn("#addGroupName");
        robot.write("EthDevs");

        robot.clickOn("#addGroupPassword");
        robot.write("DeFi");

        Group group = new Group("EthDevs", "DeFi", null, new ArrayList<>(), true);

        when(groupService.enterToGroup(anyString(), anyString(), any()))
                .thenReturn(Either.right(group));

        //When
        robot.clickOn("#enterToGroup");

        //Then
        verify(groupService).enterToGroup(anyString(), anyString(), any());
    }

    @Test
    void enterToGroup_fail(FxRobot robot){
        //Given
        login_success(robot);

        robot.clickOn("#addGroupName");
        robot.write("YouTubeDevelopers");

        robot.clickOn("#addGroupPassword");
        robot.write("YouTube2001");

        when(groupService.enterToGroup(anyString(), anyString(), any()))
                .thenReturn(Either.left(new ErrorAppDatesNoValid("Grupo no encontrado")));
        //When
        robot.clickOn("#enterToGroup");

        //Then
        verify(groupService).enterToGroup(anyString(), anyString(), any());
    }

    @Test
    void printGroupsByUser_success(FxRobot robot) {
        //Given
        login_success(robot);

        principalScreenController.setUser(new User("user1", "quevedo2dam"));

        Group group = new Group("EthDevs", "DeFi", null, List.of(), true);
        List<Group> groupList = List.of(group);

        when(groupService.getGroupsByUser(any()))
                .thenReturn(Either.right(groupList));

        //When
        Platform.runLater(() -> principalScreenController.printGroupsByUser()); //Permite modificar elementos gráficos.
        WaitForAsyncUtils.waitForFxEvents(); //Permite procesar elementos pendientes.

        //Then
        assertThat(robot.lookup("#groupsByUser")
                .queryListView()
                .getItems())
                .extracting("name")
                .contains("EthDevs");
    }

    @Test
    void printGroupsByUser_fail(FxRobot robot){
        //Given
        login_success(robot);

        principalScreenController.setUser(new User("user1", "quevedo2dam"));
        robot.clickOn("#groupsByUser");

        when(groupService.getGroupsByUser(any()))
                .thenReturn(Either.left(new ErrorAppDatesNoValid("Grupo/s no encontrado/s.")));

        //When
        Platform.runLater(() -> principalScreenController.printGroupsByUser());
        WaitForAsyncUtils.waitForFxEvents();

        //Then
        ListView<Group> listView = robot.lookup("#groupsByUser").queryListView();

        assertThat(listView.getItems().isEmpty());
        assertThat(robot.lookup("#messageScreen")
                .queryLabeled()
                .getText()
                .contains("Grupo/s no encontrado/s."));
    }

    @Test
    void addMessageToGroup(FxRobot robot) {
        //Given
        printGroupsByUser_success(robot);

        ListView<Group> groupListView = robot.lookup("#groupsByUser").queryAs(ListView.class);
        Platform.runLater(() -> groupListView.getSelectionModel().select(0));
        WaitForAsyncUtils.waitForFxEvents();

        Group group = new Group("EthDevs", "DeFi", null, List.of(), true);
        List<Message> messageList = List.of(new Message("SKRRRRRR!", new User("Jose", "mazon01"), group, LocalDateTime.now()));

        when(groupService.getGroupByName(anyString()))
                .thenReturn(Either.right(group));
        when(createMessageUseCase.createMessageAsync(any()))
                .thenReturn(CompletableFuture.completedFuture("Success."));
        when(messageService.getMessages(anyString(), any()))
                .thenReturn(Either.right(messageList));

        //When
        robot.clickOn("#createMessage");
        robot.write("SKRRRRRR!");

        robot.clickOn("#addMessage");

        //Then
        verify(groupService).getGroupByName(any());
        verify(createMessageUseCase).createMessageAsync(any());
        verify(messageService).getMessages(anyString(), any());
    }

    @Test
    void addUserToGroup_success(FxRobot robot) {
        //Given
        printGroupsByUser_success(robot);

        robot.clickOn("#addUserToGroupName");
        robot.write("Jonny Polygon");

        User user = new User("user1", "quevedo2dam");
        Group group = new Group("EthDevs", "DeFi", user, List.of(new User("Jonny Polygon", "Poly932")), false);

        ListView<Group> groupListView = robot.lookup("#groupsByUser").queryAs(ListView.class);
        Platform.runLater(() -> groupListView.getSelectionModel().select(0));
        WaitForAsyncUtils.waitForFxEvents();

        when(userService.getUserByName(anyString())).thenReturn(Either.right(user));
        when(groupService.addUserToGroup(any(), any())).thenReturn(Either.right(group));

        //When
        robot.clickOn("#addUserToGroup");

        //Then
        verify(userService).getUserByName(anyString());
        verify(groupService).addUserToGroup(any(), any());
    }

    @Test
    void addUserToGroup_fail(FxRobot robot) {
        //Given
        printGroupsByUser_success(robot);

        robot.clickOn("#addUserToGroupName");
        robot.write("Jonny Polygon");

        ListView<Group> groupListView = robot.lookup("#groupsByUser").queryAs(ListView.class);
        Platform.runLater(() -> groupListView.getSelectionModel().select(0));
        WaitForAsyncUtils.waitForFxEvents();

        when(userService.getUserByName(anyString())).thenReturn(Either.left(new ErrorAppDatesNoValid("Usuario no encontrado.")));

        //When
        robot.clickOn("#addUserToGroup");

        //Then
        verify(userService).getUserByName(anyString());
        assertThat(robot.lookup("#messageScreen")
                .queryLabeled()
                .getText()
                .contains("Usuario no encontrado."));
    }
}