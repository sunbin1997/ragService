package com.example.ragservice.domain.service;

public class Query {
    private final String text;

    public Query(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}