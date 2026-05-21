package com.learn.springboot.level09;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/**
 * Demonstrates CACHING. getPrice() pretends to be a slow, expensive lookup (an
 * external API call, a heavy query...). @Cacheable("prices") means: the FIRST
 * call for a given symbol runs the method and stores the result under that key;
 * every later call with the same symbol returns the stored value instantly,
 * WITHOUT running the method again.
 *
 * Watch the logs: "Computing price..." prints only on a cache MISS. Hit the same
 * symbol twice and you'll see the second response is near-instant with no log.
 */
@Service
public class PriceService {

    private static final Logger log = LoggerFactory.getLogger(PriceService.class);

    @Cacheable("prices")
    public BigDecimal getPrice(String symbol) {
        log.info("Computing price for '{}' (slow path — cache MISS)", symbol);
        sleepQuietly(1200); // simulate an expensive operation
        int value = ThreadLocalRandom.current().nextInt(50, 500);
        return BigDecimal.valueOf(value);
    }

    private static void sleepQuietly(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
