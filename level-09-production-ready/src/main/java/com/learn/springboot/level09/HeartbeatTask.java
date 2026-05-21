package com.learn.springboot.level09;

import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Demonstrates SCHEDULING. @Scheduled runs a method automatically on a timer —
 * no external cron needed. Common for cleanup jobs, polling, sending digests, etc.
 *
 *   fixedRate  = every N ms measured from each start
 *   fixedDelay = N ms after the previous run FINISHES
 *   cron       = a full cron expression, e.g. "0 0 * * * *" (top of every hour)
 */
@Component
public class HeartbeatTask {

    private static final Logger log = LoggerFactory.getLogger(HeartbeatTask.class);
    private final AtomicLong counter = new AtomicLong();

    @Scheduled(fixedRate = 15_000) // every 15 seconds
    public void beat() {
        log.info("💓 Heartbeat #{} — the scheduler is alive", counter.incrementAndGet());
    }
}
