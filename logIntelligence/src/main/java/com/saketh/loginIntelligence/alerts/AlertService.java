package com.saketh.loginIntelligence.alerts;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.saketh.loginIntelligence.model.LogEntry;

@Service
public class AlertService {

    private final ConcurrentHashMap<String, AtomicInteger>
            errorCountMap = new ConcurrentHashMap<>();

    private static final int ERROR_THRESHOLD = 5;

    public void analyzeLog(LogEntry log) {

        if ("ERROR".equalsIgnoreCase(log.getLevel())) {

            errorCountMap.putIfAbsent(
                    log.getServiceName(),
                    new AtomicInteger(0)
            );

            int count = errorCountMap
                    .get(log.getServiceName())
                    .incrementAndGet();

            System.out.println(
                    "ERROR COUNT for "
                            + log.getServiceName()
                            + ": "
                            + count
            );

            if (count >= ERROR_THRESHOLD) {

                triggerAlert(log.getServiceName(), count);
            }
        }
    }

    private void triggerAlert(
            String serviceName,
            int count
    ) {

        System.out.println("\n");
        System.out.println("================================");
        System.out.println("CRITICAL ALERT 🚨");
        System.out.println(
                serviceName
                        + " has high error rate!"
        );
        System.out.println(
                "Total Errors: "
                        + count
        );
        System.out.println("================================");
        System.out.println("\n");
    }
}