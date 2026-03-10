package com.one.devassists_ai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "ai_logs")
@Getter
@Setter
public class AiLogs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "model_name", nullable = false, length = 100)
    private String modelName;

    @Column(name = "prompt_token")
    private Long promptToken;

    @Column(name = "response_token")
    private Long responseToken;

    @Column(name = "response_time_ms")
    private Long responseTimeMS;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
