package com.saketh.loginIntelligence.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.saketh.loginIntelligence.dto.LogRequest;
import com.saketh.loginIntelligence.model.LogEntry;
import com.saketh.loginIntelligence.stream.LogQueue;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogQueue logQueue;

    public String ingestLog(LogRequest request) {

        LogEntry log = LogEntry.builder()
                .serviceName(request.getServiceName())
                .level(request.getLevel())
                .message(request.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        logQueue.publish(log);

        return "Log ingested successfully";
    }
}