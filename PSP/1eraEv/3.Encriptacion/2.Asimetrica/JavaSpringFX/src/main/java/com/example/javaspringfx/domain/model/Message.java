package com.example.javaspringfx.domain.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Data
public class Message {
    private String text;
    private User user;
    private Group group;
    private LocalDateTime time;
    private Map<String, String> keys = new HashMap<>();
    private String sign;
    private boolean verified;

    public Message(String text, User user, Group group, LocalDateTime time) {
        this.text = text;
        this.user = user;
        this.group = group;
        this.time = time;
        this.keys = new HashMap<>();
    }
}
