package com.chat_appms.chat_appms.service;

import com.chat_appms.chat_appms.entity.Message;
import com.chat_appms.chat_appms.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {
    
    @Autowired
    private MessageRepository messageRepository;
    
    public Message saveMessage(Long roomId, Long senderId, String content) {
        Message message = new Message();
        message.setRoomId(roomId);
        message.setSenderId(senderId);
        message.setContent(content);
        return messageRepository.save(message);
    }
    
    public List<Message> getMessagesByRoomId(Long roomId) {
        return messageRepository.findByRoomIdOrderByTimestampAsc(roomId);
    }
}

