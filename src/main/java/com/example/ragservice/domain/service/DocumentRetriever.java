package com.example.ragservice.domain.service;

public interface DocumentRetriever {
    RetrievalResponse retrieve(RetrievalRequest request);
}