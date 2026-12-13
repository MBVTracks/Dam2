package com.example.javaspringfx;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class JavaSpringFxApplication {
    public static void main(String[] args) {
        Application.launch(DIJavaFX.class, args);
    }
}
