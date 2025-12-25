package com.chat_appms.chat_appms.controller;

import com.chat_appms.chat_appms.entity.ChatRoom;
import com.chat_appms.chat_appms.entity.Message;
import com.chat_appms.chat_appms.service.ChatRoomService;
import com.chat_appms.chat_appms.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
@Tag(name = "Chat Rooms", description = "Chat room management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class ChatRoomController {
    
    @Autowired
    private ChatRoomService chatRoomService;
    
    @Autowired
    private MessageService messageService;
    
    @PostMapping
    @Operation(summary = "Create a new chat room", description = "Create a new chat room with the specified name")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Chat room created successfully"),
            @ApiResponse(responseCode = "400", description = "Failed to create chat room")
    })
    public ResponseEntity<?> createRoom(@RequestBody Map<String, String> request) {
        try {
            String name = request.get("name");
            ChatRoom room = chatRoomService.createRoom(name);
            return ResponseEntity.ok(room);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping
    @Operation(summary = "Get all chat rooms", description = "Retrieve a list of all available chat rooms")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved chat rooms")
    public ResponseEntity<List<ChatRoom>> getAllRooms() {
        return ResponseEntity.ok(chatRoomService.getAllRooms());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get chat room by ID", description = "Retrieve a specific chat room by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Chat room found"),
            @ApiResponse(responseCode = "400", description = "Chat room not found")
    })
    public ResponseEntity<?> getRoomById(@PathVariable Long id) {
        try {
            ChatRoom room = chatRoomService.getRoomById(id);
            return ResponseEntity.ok(room);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/{id}/messages")
    @Operation(summary = "Get room messages", description = "Retrieve all messages from a specific chat room")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved messages")
    public ResponseEntity<List<Message>> getRoomMessages(@PathVariable Long id) {
        List<Message> messages = messageService.getMessagesByRoomId(id);
        return ResponseEntity.ok(messages);
    }
    
    @PostMapping("/{id}/join")
    @Operation(summary = "Join a chat room", description = "Join a specific chat room")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully joined the room"),
            @ApiResponse(responseCode = "400", description = "Failed to join room")
    })
    public ResponseEntity<?> joinRoom(@PathVariable Long id, Authentication authentication) {
        try {
            ChatRoom room = chatRoomService.getRoomById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("roomId", room.getId());
            response.put("roomName", room.getName());
            response.put("username", authentication.getName());
            response.put("message", "Successfully joined room");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}

