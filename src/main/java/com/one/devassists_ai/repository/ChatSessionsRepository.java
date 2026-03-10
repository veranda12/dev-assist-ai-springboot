package com.one.devassists_ai.repository;

import com.one.devassists_ai.entity.ChatSessions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ChatSessionsRepository extends JpaRepository<ChatSessions, Long> {
    ChatSessions findByUserId(Long userId);

    Optional<ChatSessions> findByUserIdAndStatus(Long userId, String status);

    Optional<ChatSessions> findById(UUID id);
}
