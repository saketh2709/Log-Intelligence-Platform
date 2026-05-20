package com.saketh.loginIntelligence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saketh.loginIntelligence.model.LogEntry;

public interface LogRepository
        extends JpaRepository<LogEntry, Long> {

    List<LogEntry> findTop10ByOrderByTimestampDesc();

    long countByLevel(String level);
}