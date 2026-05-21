package com.learn.springboot.level02;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * LEVEL 2 — A REST controller.
 *
 * {@code @RestController} = {@code @Controller} + {@code @ResponseBody}. It tells
 * Spring MVC: "this class handles HTTP requests, and whatever my methods return
 * should be written directly into the HTTP response body (as JSON by default)."
 *
 * {@code @RequestMapping("/api")} sets a common URL prefix for every method here.
 */
@RestController
@RequestMapping("/api")
public class GreetingController {

    /**
     * The simplest endpoint. GET http://localhost:8082/api/hello
     * Returning a plain String sends it back as the response body.
     */
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring MVC! Try /api/greet/YourName";
    }

    /**
     * PATH VARIABLE. The {name} in the URL is captured and bound to the method
     * parameter via @PathVariable.
     *   GET /api/greet/Ada  ->  {"message":"Hello, Ada!", ...}
     *
     * We return a Greeting object; Jackson turns it into JSON automatically.
     */
    @GetMapping("/greet/{name}")
    public Greeting greetPath(@PathVariable String name) {
        return Greeting.of("Hello, " + name + "!", "en");
    }

    /**
     * QUERY PARAMETERS. Everything after the "?" in a URL.
     *   GET /api/greet?name=Ada&lang=es  ->  {"message":"¡Hola, Ada!", ...}
     *
     * - required=false + defaultValue make the params optional.
     * - Spring converts the raw text into the right types for you.
     */
    @GetMapping("/greet")
    public Greeting greetQuery(
            @RequestParam(defaultValue = "world") String name,
            @RequestParam(name = "lang", defaultValue = "en") String language) {

        String hello = switch (language) {
            case "es" -> "¡Hola, ";
            case "fr" -> "Bonjour, ";
            case "de" -> "Hallo, ";
            default   -> "Hello, ";
        };
        return Greeting.of(hello + name + "!", language);
    }

    /**
     * REQUEST BODY (POST). For sending data TO the server.
     * @RequestBody asks Jackson to parse the incoming JSON into a Java object.
     *
     *   POST /api/greet
     *   Content-Type: application/json
     *   { "name": "Ada" }
     *
     * Try it with curl:
     *   curl -X POST localhost:8082/api/greet -H "Content-Type: application/json" -d "{\"name\":\"Ada\"}"
     */
    @PostMapping("/greet")
    public Greeting greetBody(@RequestBody Map<String, String> body) {
        String name = body.getOrDefault("name", "anonymous");
        return Greeting.of("Hello, " + name + "! (received via POST)", "en");
    }
}
