package com.one.devassists_ai.services;

import com.one.devassists_ai.entity.ChatMessages;
import com.one.devassists_ai.entity.ChatSessions;
import com.one.devassists_ai.entity.CustomUserPrincipal;
import com.one.devassists_ai.entity.Users;
import com.one.devassists_ai.exception.BadRequestException;
import com.one.devassists_ai.exception.ResourceNotFoundException;
import com.one.devassists_ai.models.chat.ChatRequest;
import com.one.devassists_ai.models.chat.ChatResponse;
import com.one.devassists_ai.repository.ChatMessagesRepository;
import com.one.devassists_ai.repository.ChatSessionsRepository;
import com.one.devassists_ai.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ChatService {
    private final ChatSessionsRepository chatSessionsRepository;
    private final ChatMessagesRepository chatMessagesRepository;
    private final UsersRepository usersRepository;
    private final OpenAiService openAiService;
    private final GeminiClientService geminiClientService;
    @Transactional
    public ChatSessions createChatSession(Users session) {
        ChatSessions chatSessions = new ChatSessions();
        chatSessions.setId(UUID.randomUUID());
        chatSessions.setStatus("Y");
        chatSessions.setSessionTime(LocalDateTime.now());
        chatSessions.setUserId(session.getId());

        chatSessionsRepository.save(chatSessions);
        return chatSessions;
    }

    @Transactional
    public ChatResponse chat(ChatRequest request, CustomUserPrincipal principal) {
        Users user = principal.getUser();
        ChatSessions session = chatSessionsRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("Session tidak ditemukan"));


        Optional<ChatSessions> sessions = chatSessionsRepository.findByUserIdAndStatus(user.getId(), "Y");
        if (sessions.isEmpty()){
            throw new ResourceNotFoundException("No chat sessions found for user " + user.getId());
        }
        ChatSessions chatSessions = sessions.get();
        if (!chatSessions.getUserId().equals(user.getId())){
            throw new BadRequestException("The session different from the user");
        }

        ChatMessages usrMsg = new ChatMessages();
        usrMsg.setSessionId(session.getId());
        usrMsg.setRole("USER");
        usrMsg.setContent(request.getMessage());
        usrMsg.setCreatedAt(LocalDateTime.now());
        chatMessagesRepository.save(usrMsg);

        String aiReply = geminiClientService.generate(request.getMessage());

        ChatMessages botMsg = new ChatMessages();
        botMsg.setSessionId(session.getId());
        botMsg.setRole("ASSISTANT");
        botMsg.setContent(aiReply);
        botMsg.setCreatedAt(LocalDateTime.now());
        chatMessagesRepository.save(botMsg);

        return new ChatResponse(aiReply);
    }
}
