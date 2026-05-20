package com.saketh.loginIntelligence.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.saketh.loginIntelligence.model.LogEntry;
import com.saketh.loginIntelligence.repository.LogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final LogRepository logRepository;

    public List<LogEntry> getRecentLogs() {

        return logRepository
                .findTop10ByOrderByTimestampDesc();
    }

    public Map<String, Long> getStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put(
                "INFO",
                logRepository.countByLevel("INFO")
        );

        stats.put(
                "WARN",
                logRepository.countByLevel("WARN")
        );

        stats.put(
                "ERROR",
                logRepository.countByLevel("ERROR")
        );

        return stats;
    }
}