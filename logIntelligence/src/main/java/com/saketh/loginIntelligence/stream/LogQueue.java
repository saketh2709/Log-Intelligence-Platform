package com.saketh.loginIntelligence.stream;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import org.springframework.stereotype.Component;

import com.saketh.loginIntelligence.model.LogEntry;

@Component
public class LogQueue {

    private final BlockingQueue<LogEntry> queue =
            new LinkedBlockingQueue<>();

    public void publish(LogEntry log) {

        queue.offer(log);
    }

    public LogEntry consume() throws InterruptedException {

        return queue.take();
    }
}