package com.aimgame.backend.dto;

import java.sql.Timestamp;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MessengerDto {

    private Long id;

    private String sender;

    private String receiver;

    private String subject;

    private String content;

    private Timestamp sentAt;
    
}
