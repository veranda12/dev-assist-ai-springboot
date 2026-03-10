package com.one.devassists_ai.repository;

import com.one.devassists_ai.entity.AiLogs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiLogsRepository extends JpaRepository<AiLogs, Integer> {
}
