package cz.smarteon.smart.home.ai.controller;

import cz.smarteon.smart.home.ai.service.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {

    private final AIService aiService;

    public DocumentController(AIService aiService) {
        this.aiService = aiService;
    }

    private Map<String, Object> formatResponse(Object data) {
        return new LinkedHashMap<>();
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getDocumentsInfo() {
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }

    @GetMapping("/upload")
    public ResponseEntity<Map<String, Object>> getUploadInfo() {
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }

    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> uploadDocument(@RequestParam("file") MultipartFile file) {
        try {
            aiService.processAndStoreDocument(file);
            return ResponseEntity.ok(formatResponse(new HashMap<>()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(formatResponse(new HashMap<>()));
        }
    }
}
