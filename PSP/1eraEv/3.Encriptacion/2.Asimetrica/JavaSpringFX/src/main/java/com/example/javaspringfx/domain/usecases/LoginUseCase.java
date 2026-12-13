package com.example.javaspringfx.domain.usecases;

import com.example.javaspringfx.domain.model.User;
import com.example.javaspringfx.domain.service.UserService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class LoginUseCase {

    private final UserService userService;

    public LoginUseCase(UserService userService) {
        this.userService = userService;
    }

    @Async
    public CompletableFuture<String> userLoginAsync(User user){
        userService.login(user);
        return CompletableFuture.completedFuture("Success.");
    }
}
