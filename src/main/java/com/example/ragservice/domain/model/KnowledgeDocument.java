package com.example.ragservice.domain.model;

public class KnowledgeDocument {
    private String documentId;
    private String chapterId;
    private String fileName;
    private float score;
    private String chunkContent;

    public KnowledgeDocument() {
    }

    public KnowledgeDocument(String documentId, String chapterId, String fileName, float score, String chunkContent) {
        this.documentId = documentId;
        this.chapterId = chapterId;
        this.fileName = fileName;
        this.score = score;
        this.chunkContent = chunkContent;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getChapterId() {
        return chapterId;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public String getChunkContent() {
        return chunkContent;
    }

    public void setChunkContent(String chunkContent) {
        this.chunkContent = chunkContent;
    }
}