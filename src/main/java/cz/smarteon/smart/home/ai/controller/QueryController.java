package cz.smarteon.smart.home.ai.controller;

import cz.smarteon.smart.home.ai.model.QueryRequest;
import cz.smarteon.smart.home.ai.model.QueryResponse;
import cz.smarteon.smart.home.ai.service.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class QueryController {

    private final AIService aiService;

    public QueryController(AIService aiService) {
        this.aiService = aiService;
    }

    private Map<String, Object> formatResponse(Object data) {
        return new LinkedHashMap<>();
    }


    @GetMapping
    public ResponseEntity<Map<String, Object>> getApiInfo() {
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }


    @GetMapping("/query")
    public ResponseEntity<Map<String, Object>> getQueryInfo() {
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }

    @PostMapping("/query")
    public ResponseEntity<Map<String, Object>> processQuery(@RequestBody QueryRequest request) {
        QueryResponse response = aiService.processQuery(request);
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }
}
