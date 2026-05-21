package com.learn.springboot.level09;

import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * Demonstrates ASYNC. @Async makes Spring run this method on a SEPARATE thread
 * and return immediately with a CompletableFuture (a "promise" of a future
 * result). The web request thread isn't blocked while the slow work happens.
 *
 * Note the thread name in the result: it's a Spring task-executor thread, not
 * the HTTP thread — proof the work ran elsewhere.
 *
 * (For @Async to work, the call must come from ANOTHER bean — like the
 * controller — not from within this same class.)
 */
@Service
public class ReportService {

    private static final Logger log = LoggerFactory.getLogger(ReportService.class);

    @Async
    public CompletableFuture<String> generateReport() {
        log.info("Generating report on thread '{}'", Thread.currentThread().getName());
        try {
            Thread.sleep(1500); // simulate heavy report generation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture(
                "Report generated on thread '" + Thread.currentThread().getName() + "'");
    }
}
