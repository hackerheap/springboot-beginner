package com.learn.springboot.level03;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * A controller that depends on services — and lets Spring wire them in.
 *
 * Watch the constructor: it asks for TWO QuoteService beans.
 *  - The first parameter has no qualifier, so Spring injects the @Primary one
 *    (RandomQuoteService).
 *  - The second uses @Qualifier("fixed") to demand the bean named "fixed"
 *    (FixedQuoteService).
 *
 * The controller has no idea how quotes are produced. It just declares what it
 * needs. That decoupling is the whole point of dependency injection.
 */
@RestController
@RequestMapping("/api")
public class QuoteController {

    private final QuoteService quoteService;        // the @Primary bean
    private final QuoteService fixedQuoteService;   // selected by name

    public QuoteController(QuoteService quoteService,
                           @Qualifier("fixed") QuoteService fixedQuoteService) {
        this.quoteService = quoteService;
        this.fixedQuoteService = fixedQuoteService;
    }

    @GetMapping("/quote")
    public String randomQuote() {
        return quoteService.randomQuote();
    }

    @GetMapping("/quote/fixed")
    public String fixedQuote() {
        return fixedQuoteService.randomQuote();
    }

    @GetMapping("/quotes")
    public List<String> allQuotes() {
        return quoteService.allQuotes();
    }
}
