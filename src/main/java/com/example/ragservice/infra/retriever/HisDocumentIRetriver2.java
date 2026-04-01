package com.example.ragservice.infra.retriever;

import com.example.ragservice.domain.service.KnowledgeService;
import com.example.ragservice.domain.service.Document;
import com.example.ragservice.domain.service.RetrievalRequest;
import com.example.ragservice.domain.service.RetrievalResponse;
import com.example.ragservice.domain.service.SimpleRetrievalResponse;
import com.example.ragservice.infra.config.HisDocument2Config;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class HisDocumentIRetriver2 implements KnowledgeService {

    private final HisDocument2Config config;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public HisDocumentIRetriver2(HisDocument2Config config) {
        this.config = config;
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public RetrievalResponse retrieve(RetrievalRequest request) {
        try {
            String token = getDynamicToken();
            List<Document> documents = recallDocuments(request.getQuery(), token);
            return new SimpleRetrievalResponse(documents);
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve documents from HisDocument2", e);
        }
    }

    private String getDynamicToken() throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + config.getStaticKey());
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                config.getTokenUrl(),
                HttpMethod.GET,
                entity,
                String.class
        );

        JsonNode root = objectMapper.readTree(response.getBody());
        return root.get("token").asText();
    }

    private List<Document> recallDocuments(String query, String token) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("Content-Type", "application/json");

        String requestBody = String.format(
                "{\"scene_code\":\"%s\",\"app_id\":\"%s\",\"user_id\":\"%s\",\"top_n\":%d,\"query\":\"%s\"}",
                config.getSceneCode(),
                config.getAppId(),
                "default", // 假设默认用户ID
                config.getTopN(),
                query
        );

        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                config.getRecallUrl(),
                HttpMethod.POST,
                entity,
                String.class
        );

        return parseDocuments(response.getBody());
    }

    private List<Document> parseDocuments(String responseBody) throws Exception {
        List<Document> documents = new ArrayList<>();
        JsonNode root = objectMapper.readTree(responseBody);
        JsonNode items = root.get("results"); // 假设知识库B的返回字段不同

        if (items != null && items.isArray()) {
            for (JsonNode item : items) {
                String documentId = item.get("docId").asText(); // 假设字段名不同
                String chapterId = item.get("sectionId").asText(); // 假设字段名不同
                String fileName = item.get("docName").asText(); // 假设字段名不同
                float score = (float) item.get("relevance").asDouble(); // 假设字段名不同
                String chunkContent = item.get("content").asText(); // 假设字段名不同

                Document document = new Document(
                        documentId,
                        chunkContent,
                        null
                );
                document.getMetadata().put("chapterId", chapterId);
                document.getMetadata().put("fileName", fileName);
                document.getMetadata().put("score", score);

                documents.add(document);
            }
        }

        return documents;
    }

    @Override
    public String getKnowledgeBaseName() {
        return "HisDocument2";
    }
}