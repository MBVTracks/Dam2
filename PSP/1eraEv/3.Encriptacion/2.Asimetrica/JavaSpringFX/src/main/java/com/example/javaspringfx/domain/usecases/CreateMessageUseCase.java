package com.example.javaspringfx.domain.usecases;

import com.example.javaspringfx.domain.model.Message;
import com.example.javaspringfx.domain.service.MessageService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class CreateMessageUseCase {

    private final MessageService messageService;

    public CreateMessageUseCase(MessageService messageService) {
        this.messageService = messageService;
    }

    @Async
    public CompletableFuture<String> createMessageAsync(Message message) {
        messageService.createMessage(message);
        return CompletableFuture.completedFuture("Success.");
    }
}
