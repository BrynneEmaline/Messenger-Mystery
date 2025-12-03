package com.aimgame.backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MessengerRequestDto {

    private String sender;

    private String receiver;

    private String subject;

    private String content;
    
}
