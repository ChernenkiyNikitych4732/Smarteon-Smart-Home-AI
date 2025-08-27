package cz.smarteon.smart.home.ai.controller;

import cz.smarteon.smart.home.ai.model.Feedback;
import cz.smarteon.smart.home.ai.service.FeedbackService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    private Map<String, Object> formatResponse(Object data) {
        return new LinkedHashMap<>();
    }

    @GetMapping("/feedback")
    public ResponseEntity<Map<String, Object>> getFeedbackInfo() {
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }

    @PostMapping("/feedback")
    public ResponseEntity<Map<String, Object>> submitFeedback(@RequestBody Feedback feedback) {
        feedbackService.processFeedback(feedback);
        return ResponseEntity.ok(formatResponse(new HashMap<>()));
    }
}
