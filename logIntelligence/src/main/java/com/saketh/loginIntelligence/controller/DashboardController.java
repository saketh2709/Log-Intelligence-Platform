package com.saketh.loginIntelligence.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saketh.loginIntelligence.model.LogEntry;
import com.saketh.loginIntelligence.repository.LogRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DashboardController {

    private final LogRepository logRepository;

    @GetMapping("/logs")
    public List<LogEntry> getLogs() {

        return logRepository.findAll();
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats() {

        List<LogEntry> logs = logRepository.findAll();

        long total = logs.size();

        long errors = logs.stream()
                .filter(log ->
                        log.getLevel() != null &&
                        log.getLevel().equalsIgnoreCase("ERROR"))
                .count();

        long warnings = logs.stream()
                .filter(log ->
                        log.getLevel() != null &&
                        log.getLevel().equalsIgnoreCase("WARN"))
                .count();

        long infos = logs.stream()
                .filter(log ->
                        log.getLevel() != null &&
                        log.getLevel().equalsIgnoreCase("INFO"))
                .count();

        // ERROR DETECTION
        Map<String, Long> errorCountsByService =
                logs.stream()

                        .filter(log ->
                                log.getLevel() != null &&
                                log.getLevel().equalsIgnoreCase("ERROR"))

                        .collect(Collectors.groupingBy(
                                LogEntry::getServiceName,
                                Collectors.counting()
                        ));

        List<String> unstableServices =
                errorCountsByService.entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() >= 5)
                        .map(Map.Entry::getKey)
                        .toList();

        // WARN DETECTION
        Map<String, Long> warnCountsByService =
                logs.stream()

                        .filter(log ->
                                log.getLevel() != null &&
                                log.getLevel().equalsIgnoreCase("WARN"))

                        .collect(Collectors.groupingBy(
                                LogEntry::getServiceName,
                                Collectors.counting()
                        ));

        List<String> slowServices =
                warnCountsByService.entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() >= 3)
                        .map(Map.Entry::getKey)
                        .toList();

        // HEALTHY SERVICES
        Set<String> allServices =
                logs.stream()
                        .map(LogEntry::getServiceName)
                        .collect(Collectors.toSet());

        List<String> healthyServices =
                allServices.stream()

                        .filter(service ->
                                !unstableServices.contains(service))

                        .filter(service ->
                                !slowServices.contains(service))

                        .toList();

        // FAILURE PATTERNS
        Map<String, Long> repeatedFailures =
                logs.stream()

                        .filter(log ->
                                log.getLevel() != null &&
                                log.getLevel().equalsIgnoreCase("ERROR"))

                        .collect(Collectors.groupingBy(
                                LogEntry::getMessage,
                                Collectors.counting()
                        ));

        Map<String, Long> criticalPatterns =
                repeatedFailures.entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() >= 3)
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue
                        ));

        // AI ROOT CAUSE INSIGHTS
        List<String> aiInsights = new ArrayList<>();

        for (LogEntry log : logs) {

            if (log.getMessage() == null) continue;

            String msg = log.getMessage().toLowerCase();

            if (msg.contains("database")) {

                aiInsights.add(
                        "Possible database overload or connection pool issue detected."
                );
            }

            if (msg.contains("jwt")) {

                aiInsights.add(
                        "Authentication token validation failures increasing."
                );
            }

            if (msg.contains("timeout")) {

                aiInsights.add(
                        "Network latency or backend response bottleneck detected."
                );
            }

            if (msg.contains("memory")) {

                aiInsights.add(
                        "Potential memory pressure detected in service."
                );
            }

            if (msg.contains("disk")) {

                aiInsights.add(
                        "Disk utilization issue may be affecting application performance."
                );
            }
        }

        // REMOVE DUPLICATES
        aiInsights = aiInsights.stream().distinct().toList();

        Map<String, Object> stats = new HashMap<>();

        stats.put("total", total);
        stats.put("errors", errors);
        stats.put("warnings", warnings);
        stats.put("infos", infos);

        stats.put("unstableServices", unstableServices);
        stats.put("slowServices", slowServices);
        stats.put("healthyServices", healthyServices);

        stats.put("criticalPatterns", criticalPatterns);

        stats.put("aiInsights", aiInsights);

        return stats;
    }
}