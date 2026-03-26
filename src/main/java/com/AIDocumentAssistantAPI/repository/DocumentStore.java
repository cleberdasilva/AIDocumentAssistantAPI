package com.AIDocumentAssistantAPI.repository;

import org.springframework.stereotype.Component;

@Component
public class DocumentStore {
    private String documentContent;

    public String getDocumentContent() {
        return documentContent;
    }

    public void setDocumentContent(String documentContent) {
        this.documentContent = documentContent;
    }
}
