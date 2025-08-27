package cz.smarteon.smart.home.ai.service;

import cz.smarteon.smart.home.ai.model.QueryRequest;
import cz.smarteon.smart.home.ai.model.QueryResponse;
import org.springframework.web.multipart.MultipartFile;

public interface AIService {
    QueryResponse processQuery(QueryRequest request);
    String generateResponse(String question, String context);
    void processAndStoreDocument(MultipartFile file);
}