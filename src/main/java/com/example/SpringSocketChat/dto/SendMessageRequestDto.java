package com.example.SpringSocketChat.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SendMessageRequestDto {

    private String content;
    private String sender;
    private String roomId;
}