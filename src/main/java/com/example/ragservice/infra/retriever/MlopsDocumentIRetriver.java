package com.example.ragservice.infra.retriever;

import com.example.ragservice.domain.service.KnowledgeService;
import com.example.ragservice.domain.service.Document;
import com.example.ragservice.domain.service.RetrievalRequest;
import com.example.ragservice.domain.service.RetrievalResponse;
import com.example.ragservice.domain.service.SimpleRetrievalResponse;
import com.example.ragservice.infra.config.MlopsDocumentConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Component
public class MlopsDocumentIRetriver implements KnowledgeService {

    private final MlopsDocumentConfig config;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public MlopsDocumentIRetriver(MlopsDocumentConfig config) {
        this.config = config;
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public RetrievalResponse retrieve(RetrievalRequest request) {
        try {
            List<Document> documents = recallDocuments(request.getQuery());
            return new SimpleRetrievalResponse(documents);
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve documents from MlopsDocument", e);
        }
    }

    private List<Document> recallDocuments(String query) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        // 将固定密钥进行base64编码后放入请求头
        String encodedKey = Base64.getEncoder().encodeToString(config.getStaticKey().getBytes());
        headers.set("Authorization", "Basic " + encodedKey);
        headers.set("Content-Type", "application/json");

        String requestBody = String.format(
                "{\"knowledge_base\":\"%s\",\"algorithm\":\"%s\",\"top_n\":%d,\"query\":\"%s\"}",
                config.getKnowledgeBaseName(),
                config.getAlgorithm(),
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
        JsonNode items = root.get("documents"); // 假设知识库C的返回字段不同

        if (items != null && items.isArray()) {
            for (JsonNode item : items) {
                String documentId = item.get("documentId").asText();
                String documentName = item.get("documentName").asText();
                float rrfScore = (float) item.get("rrfScore").asDouble();
                String createTime = item.get("createTime").asText();
                String chunkContent = item.get("content").asText(); // 假设内容字段为content

                Document document = new Document(
                        documentId,
                        chunkContent,
                        null
                );
                document.getMetadata().put("documentName", documentName);
                document.getMetadata().put("rrfScore", rrfScore);
                document.getMetadata().put("createTime", createTime);

                documents.add(document);
            }
        }

        return documents;
    }

    @Override
    public String getKnowledgeBaseName() {
        return "MlopsDocument";
    }
}