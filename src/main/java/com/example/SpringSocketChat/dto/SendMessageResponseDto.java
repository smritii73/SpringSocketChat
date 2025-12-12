package com.example.SpringSocketChat.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SendMessageResponseDto {

    private String content;
    private String sender;

}