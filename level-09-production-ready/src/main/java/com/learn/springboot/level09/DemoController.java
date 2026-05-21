package com.learn.springboot.level09;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * The @Tag and @Operation annotations enrich the auto-generated OpenAPI docs.
 * Visit /swagger-ui.html to see (and CALL) these endpoints in an interactive UI.
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Demo", description = "Caching and async demonstrations")
public class DemoController {

    private final PriceService priceService;
    private final ReportService reportService;

    public DemoController(PriceService priceService, ReportService reportService) {
        this.priceService = priceService;
        this.reportService = reportService;
    }

    @Operation(summary = "Get a price (cached)",
            description = "First call is slow (~1.2s, cache miss). Repeat the same symbol — it returns instantly from cache.")
    @GetMapping("/price/{symbol}")
    public Map<String, Object> price(@PathVariable String symbol) {
        long start = System.currentTimeMillis();
        BigDecimal price = priceService.getPrice(symbol.toUpperCase());
        long tookMs = System.currentTimeMillis() - start;

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("symbol", symbol.toUpperCase());
        result.put("price", price);
        result.put("tookMs", tookMs);
        result.put("servedFrom", tookMs < 100 ? "cache ⚡" : "freshly computed 🐢");
        return result;
    }

    @Operation(summary = "Generate a report (async)",
            description = "Runs on a background thread and completes after ~1.5s. Note the thread name in the result.")
    @GetMapping("/report")
    public CompletableFuture<String> report() {
        return reportService.generateReport();
    }
}
