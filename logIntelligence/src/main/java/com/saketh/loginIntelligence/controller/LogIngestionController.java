package com.saketh.loginIntelligence.controller;

import com.saketh.loginIntelligence.dto.LogRequest;
import com.saketh.loginIntelligence.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogIngestionController {

    private final LogService logService;

    @PostMapping
    public String ingestLog(
            @RequestBody LogRequest request
    ) {

        return logService.ingestLog(request);
    }
}