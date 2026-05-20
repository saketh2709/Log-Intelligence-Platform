package com.saketh.loginIntelligence.stream;

import org.springframework.stereotype.Component;

import com.saketh.loginIntelligence.alerts.AlertService;
import com.saketh.loginIntelligence.model.LogEntry;
import com.saketh.loginIntelligence.repository.LogRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LogConsumerWorker {

    private final LogQueue logQueue;
    private final LogRepository logRepository;
    private final AlertService alertService;

    @PostConstruct
    public void startWorker() {

        Thread worker = new Thread(() -> {

            while (true) {

                try {

                    LogEntry log = logQueue.consume();

                    System.out.println(
                            "Processing Log: "
                                    + log.getMessage()
                    );

                    logRepository.save(log);
                    alertService.analyzeLog(log);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });

        worker.setName("log-consumer-thread");

        worker.start();
    }
}