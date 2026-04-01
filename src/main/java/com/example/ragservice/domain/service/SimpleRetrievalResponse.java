package com.example.ragservice.domain.service;

import java.util.List;

public class SimpleRetrievalResponse implements RetrievalResponse {
    private final List<Document> documents;

    public SimpleRetrievalResponse(List<Document> documents) {
        this.documents = documents;
    }

    @Override
    public List<Document> getDocuments() {
        return documents;
    }
}