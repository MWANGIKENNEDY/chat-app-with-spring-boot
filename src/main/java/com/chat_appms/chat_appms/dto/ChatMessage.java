package com.chat_appms.chat_appms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {
    private String type; // JOIN, MESSAGE, LEAVE
    private Long roomId;
    private Long senderId;
    private String senderUsername;
    private String content;
    private String timestamp;
}

