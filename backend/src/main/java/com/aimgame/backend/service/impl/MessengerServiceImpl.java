package com.aimgame.backend.service.impl;
import java.util.List;

import com.aimgame.backend.dto.MessengerDto;
import com.aimgame.backend.dto.MessengerRequestDto;
import com.aimgame.backend.service.MessengerService;

public class MessengerServiceImpl implements MessengerService {
    
    List<MessengerDto> getMessages();

    MessengerDto getMessageById(Long messageId);

    void sendMessage(MessengerRequestDto messengerRequestDto);

    void deleteMessage(Long messageId);
}
