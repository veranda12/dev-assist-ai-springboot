package com.one.devassists_ai.controllers;

import com.one.devassists_ai.entity.ChatSessions;
import com.one.devassists_ai.entity.CustomUserPrincipal;
import com.one.devassists_ai.entity.Users;
import com.one.devassists_ai.models.ApiResponse;
import com.one.devassists_ai.models.chat.ChatRequest;
import com.one.devassists_ai.models.chat.ChatResponse;
import com.one.devassists_ai.services.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @GetMapping("")
    public ResponseEntity<ApiResponse<ChatSessions>> sendMessage(
            @AuthenticationPrincipal CustomUserPrincipal principal) {
        ChatSessions chatSessions = chatService.createChatSession(principal.getUser());
        return ResponseEntity.status(201).body(ApiResponse.created(chatSessions));
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<ChatResponse>> chat(@RequestBody ChatRequest chatRequest,
                                                          @AuthenticationPrincipal CustomUserPrincipal principal) {
        ChatResponse response = chatService.chat(chatRequest, principal);
        return ResponseEntity.status(201).body(ApiResponse.created(response));
    }
}
