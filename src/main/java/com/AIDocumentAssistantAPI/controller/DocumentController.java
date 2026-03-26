package com.AIDocumentAssistantAPI.controller;

import com.AIDocumentAssistantAPI.repository.DocumentStore;
import com.AIDocumentAssistantAPI.service.OpenAIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DocumentController {

    private final DocumentStore store;
    private final OpenAIService aiService;

    public DocumentController(DocumentStore store, OpenAIService aiService) {
        this.store = store;
        this.aiService = aiService;
    }

    @PostMapping("/documents")
    public ResponseEntity<String> upload(@RequestBody String document) {
        store.setDocumentContent(document);
        return ResponseEntity.ok("Document saved");
    }

    @PostMapping("/ask")
    public ResponseEntity<String> ask(@RequestBody String question) {
        String context = store.getDocumentContent();
        String answer = aiService.askQuestion(context, question);
        return ResponseEntity.ok(answer);
    }
}