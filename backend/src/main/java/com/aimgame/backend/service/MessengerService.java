package com.aimgame.backend.service;

import java.util.List;

import com.aimgame.backend.dto.MessengerDto;
import com.aimgame.backend.dto.MessengerRequestDto;

public interface MessengerService {

    List<MessengerDto> getMessages();

    MessengerDto getMessageById(Long messageId);

    void sendMessage(MessengerRequestDto messengerRequestDto);

    void deleteMessage(Long messageId);
    
}
