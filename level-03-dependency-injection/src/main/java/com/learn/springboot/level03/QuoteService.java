package com.learn.springboot.level03;

import java.util.List;

/**
 * An INTERFACE describing a capability: "give me quotes."
 *
 * Coding to an interface (not a concrete class) is a best practice that DI
 * makes effortless. Your controller will depend on this interface; Spring
 * decides which concrete implementation to inject. Swapping implementations
 * later requires zero changes to the controller.
 */
public interface QuoteService {

    /** @return a single quote (the implementation decides how to pick it) */
    String randomQuote();

    /** @return all available quotes */
    List<String> allQuotes();
}
