package com.chat_appms.chat_appms.service;

import com.chat_appms.chat_appms.entity.ChatRoom;
import com.chat_appms.chat_appms.repository.ChatRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChatRoomService {
    
    @Autowired
    private ChatRoomRepository chatRoomRepository;
    
    public ChatRoom createRoom(String name) {
        if (chatRoomRepository.existsByName(name)) {
            throw new RuntimeException("Chat room already exists");
        }
        
        ChatRoom room = new ChatRoom();
        room.setName(name);
        return chatRoomRepository.save(room);
    }
    
    public ChatRoom getRoomById(Long id) {
        return chatRoomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chat room not found"));
    }
    
    public ChatRoom getRoomByName(String name) {
        return chatRoomRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Chat room not found"));
    }
    
    public List<ChatRoom> getAllRooms() {
        return chatRoomRepository.findAll();
    }
    
    public Optional<ChatRoom> findRoomByName(String name) {
        return chatRoomRepository.findByName(name);
    }
}

