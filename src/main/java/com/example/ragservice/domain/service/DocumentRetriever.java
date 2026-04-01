package com.example.ragservice.domain.service;

import java.util.List;
import java.util.function.Function;

public interface DocumentRetriever extends Function<Query, List<Document>> {
}