package org.example.model;

public enum Genre {
    FICTION,
    NON_FICTION;


    public static Genre fromString(String text) {
        if ("Fiction".equalsIgnoreCase(text)) {
            return FICTION;
        } else if ("Non Fiction".equalsIgnoreCase(text.trim())) {
            return NON_FICTION;
        }
        throw new IllegalArgumentException("Unknown genre: " + text);
    }
}