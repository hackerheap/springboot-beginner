package com.learn.springboot.level03;

import java.util.List;
import java.util.Random;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * One implementation of QuoteService — returns a RANDOM quote each time.
 *
 * Two annotations to notice:
 *
 *  @Service  — a "stereotype". Functionally it's @Component (Spring creates a
 *              bean), but it documents intent: "this holds business logic."
 *
 *  @Primary  — there are TWO QuoteService beans in this app. When something asks
 *              for a QuoteService without being specific, Spring would normally
 *              complain ("which one?"). @Primary breaks the tie: "use me by default."
 *
 * CONSTRUCTOR INJECTION: this class needs a Random. It declares that need in its
 * constructor, and Spring passes the Random bean (from AppConfig) in. Constructor
 * injection is the recommended style — it makes dependencies explicit and lets
 * the field be `final`.
 */
@Service
@Primary
public class RandomQuoteService implements QuoteService {

    private static final List<String> QUOTES = List.of(
            "Simplicity is the soul of efficiency. — Austin Freeman",
            "Programs must be written for people to read. — Harold Abelson",
            "Make it work, make it right, make it fast. — Kent Beck",
            "The best way to predict the future is to invent it. — Alan Kay",
            "Talk is cheap. Show me the code. — Linus Torvalds"
    );

    private final Random random;

    // No @Autowired needed: when a class has a single constructor, Spring uses it automatically.
    public RandomQuoteService(Random random) {
        this.random = random;
    }

    @Override
    public String randomQuote() {
        return QUOTES.get(random.nextInt(QUOTES.size()));
    }

    @Override
    public List<String> allQuotes() {
        return QUOTES;
    }
}
