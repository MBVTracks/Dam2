package com.example.javaspringfx.domain.model;

import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Message {
    private String text;
    private User user;
    private Group group;
    private LocalDateTime time;
    public Message(String text, User user, Group group, LocalDateTime time) {
        this.text = text;
        this.user = user;
        this.group = group;
        this.time = time;
    }
}
