package com.example.javaspringfx;

import com.example.javaspringfx.ui.screen.PrincipalScreenController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Log4j2
@Component
public class MainFX implements ApplicationListener<DIJavaFX.StageReadyEvent> {

    private final FXMLLoader fxmlLoader;

    public MainFX(FXMLLoader fxmlLoader) {
        this.fxmlLoader = fxmlLoader;
    }

    @Override
    public void onApplicationEvent(DIJavaFX.StageReadyEvent event) {
        try {
            Stage stage = event.getStage();
            Parent fxmlParent = fxmlLoader.load(getClass().getResourceAsStream("/fxml/mainScreen.fxml"));
            PrincipalScreenController controller = fxmlLoader.getController();
            stage.setScene(new Scene(fxmlParent));
            stage.show();
        } catch (IOException e) {
            System.exit(0);
        }
    }
}
