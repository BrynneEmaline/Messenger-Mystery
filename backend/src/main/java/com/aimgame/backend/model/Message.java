package com.aimgame.backend.model;

import java.sql.Timestamp;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Message {
    
    private Long id;

    private String sender;

    private String receiver;

    private String subject;

    private String content;

    private Timestamp sentAt;
}
