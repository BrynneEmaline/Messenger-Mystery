package com.aimgame.backend.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.aimgame.backend.service.MessengerService;
import com.aimgame.backend.dto.MessengerDto;
import com.aimgame.backend.dto.MessengerRequestDto;

@RestController
@RequestMapping("/messenger")
@RequiredArgsConstructor
public class MessengerController {

    private final MessengerService messengerService;

    @GetMapping("/messages")
    public List<MessengerDto> getMessages() {
        return messengerService.getMessages();
    }

    @GetMapping("/messages/{messageId}")
    public MessengerDto getMessageById(@PathVariable Long messageId) {
        return messengerService.getMessageById(messageId);
    }

    @PostMapping("/messages")
    public void sendMessage(@RequestBody MessengerRequestDto messengerRequestDto) {
        messengerService.sendMessage(messengerRequestDto);
    }

    @DeleteMapping("/messages/{messageId}")
    public void deleteMessage(@PathVariable Long messageId) {
        messengerService.deleteMessage(messageId);
    }

}
