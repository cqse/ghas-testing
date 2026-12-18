package com.cqse.ghastesting;

/** Formats greetings. */
public final class Greeter {

    private Greeter() {
        // Utility class.
    }

    /** @return a greeting that addresses the given name. */
    public static String greet(String name) {
        return "Hello, " + name + "!";
    }
}
