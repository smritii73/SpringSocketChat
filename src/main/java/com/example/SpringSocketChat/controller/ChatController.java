package com.example.SpringSocketChat.controller;

import com.example.SpringSocketChat.dto.SendMessageRequestDto;
import com.example.SpringSocketChat.dto.SendMessageResponseDto;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate simpMessagingTemplate;

    @MessageMapping("/messages/send")
    public void sendMessage(SendMessageRequestDto requestDto) {

        log.info("Received message content: {}, sender: {}", requestDto.getContent(), requestDto.getSender());
        SendMessageResponseDto responseDto = SendMessageResponseDto
                .builder()
                .content("Message received successfully from " + requestDto.getSender() + ": " + requestDto.getContent())
                .sender(requestDto.getSender())
                .build();
        log.info("Sending message to room: {}", "/topic/messages/"+requestDto.getRoomId());
        simpMessagingTemplate.convertAndSend("/topic/messages/"+requestDto.getRoomId(), responseDto);

    }
}