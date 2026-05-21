package com.learn.springboot.level03;

import java.util.List;

import org.springframework.stereotype.Service;

/**
 * A SECOND implementation of QuoteService — always returns the same quote.
 *
 * @Service("fixed") gives this bean an explicit NAME: "fixed". That name lets us
 * select it deliberately with @Qualifier("fixed") elsewhere, even though
 * RandomQuoteService is the @Primary default.
 *
 * This is the power of DI + interfaces: two interchangeable implementations,
 * chosen by configuration, with no code changes to the things that use them.
 */
@Service("fixed")
public class FixedQuoteService implements QuoteService {

    @Override
    public String randomQuote() {
        return "Stay hungry, stay foolish. — Steve Jobs";
    }

    @Override
    public List<String> allQuotes() {
        return List.of(randomQuote());
    }
}
