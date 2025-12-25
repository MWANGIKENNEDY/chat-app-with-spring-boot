package com.chat_appms.chat_appms.controller;

import com.chat_appms.chat_appms.dto.ChatMessage;
import com.chat_appms.chat_appms.entity.Message;
import com.chat_appms.chat_appms.service.ChatRoomService;
import com.chat_appms.chat_appms.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class WebSocketController {
    
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private ChatRoomService chatRoomService;
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) {
        // Save message to database
        Message savedMessage = messageService.saveMessage(
                chatMessage.getRoomId(),
                chatMessage.getSenderId(),
                chatMessage.getContent()
        );
        
        // Update timestamp from saved message
        chatMessage.setTimestamp(savedMessage.getTimestamp().format(formatter));
        
        // Broadcast to room-specific topic
        messagingTemplate.convertAndSend("/topic/room." + chatMessage.getRoomId(), chatMessage);
        
        return chatMessage;
    }
    
    @MessageMapping("/chat.addUser")
    @SendTo("/topic/public")
    public ChatMessage addUser(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        // Add username in websocket session
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSenderUsername());
        headerAccessor.getSessionAttributes().put("roomId", chatMessage.getRoomId());
        
        // Verify room exists
        try {
            chatRoomService.getRoomById(chatMessage.getRoomId());
        } catch (Exception e) {
            chatMessage.setContent("Error: Room not found");
            return chatMessage;
        }
        
        // Broadcast join message to room
        chatMessage.setType("JOIN");
        chatMessage.setContent(chatMessage.getSenderUsername() + " joined the chat");
        chatMessage.setTimestamp(LocalDateTime.now().format(formatter));
        
        messagingTemplate.convertAndSend("/topic/room." + chatMessage.getRoomId(), chatMessage);
        
        return chatMessage;
    }
    
    @MessageMapping("/chat.leave")
    public void leaveRoom(@Payload ChatMessage chatMessage) {
        chatMessage.setType("LEAVE");
        chatMessage.setContent(chatMessage.getSenderUsername() + " left the chat");
        chatMessage.setTimestamp(LocalDateTime.now().format(formatter));
        
        // Broadcast leave message to room
        messagingTemplate.convertAndSend("/topic/room." + chatMessage.getRoomId(), chatMessage);
    }
}

