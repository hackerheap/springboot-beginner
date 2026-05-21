package com.learn.springboot.level01;

import org.springframework.stereotype.Component;

/**
 * A simple bean.
 *
 * {@code @Component} tells Spring: "during startup, scan-find this class,
 * create ONE instance of it, and keep it in the container." Any other bean
 * that asks for a Greeter (like our CommandLineRunner) will be handed this
 * same shared instance.
 *
 * You did not write `new Greeter()` anywhere — that is the whole point. Spring
 * owns the lifecycle of its beans. This is "Inversion of Control" (IoC):
 * you give up control of object creation to the framework.
 */
@Component
public class Greeter {

    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
