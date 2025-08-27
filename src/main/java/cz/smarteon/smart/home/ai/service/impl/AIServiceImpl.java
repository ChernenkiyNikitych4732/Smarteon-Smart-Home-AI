package cz.smarteon.smart.home.ai.service.impl;

import cz.smarteon.smart.home.ai.model.*;
import cz.smarteon.smart.home.ai.service.AIService;
import cz.smarteon.smart.home.ai.service.DocumentProcessorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AIServiceImpl implements AIService {

    private static final Logger log = LoggerFactory.getLogger(AIServiceImpl.class);
    private final DocumentProcessorService documentProcessorService;
    private final List<Document> processedDocuments = new ArrayList<>();
    public AIServiceImpl(DocumentProcessorService documentProcessorService) {
        this.documentProcessorService = documentProcessorService;
    }

    @Override
    public QueryResponse processQuery(QueryRequest request) {
        log.info("Processing AI query: {}", request.getQuestion());
        String context = findRelevantContext(request.getQuestion());
        String answer = generateResponse(request.getQuestion(), context);
        QueryResponse response = new QueryResponse();
        response.setAnswer(answer);
        response.setSessionId(request.getSessionId());
        response.setResponseId(UUID.randomUUID().toString());
        response.setContextReferences(findContextReferences(context));
        
        return response;
    }

    @Override
    public String generateResponse(String question, String context) {
        return "Based on the documentation analysis: " + 
               "For your question about '" + question + "', " +
               "I found relevant information in our technical documents. " +
               "The recommended approach is to follow manufacturer guidelines. " +
               (context != null ? "Context: " + context.substring(0, Math.min(100, context.length())) : "");
    }

    @Override
    public void processAndStoreDocument(MultipartFile file) {
        Document document = documentProcessorService.processDocument(file);
        if (document.getStatus() == ProcessingStatus.COMPLETED) {
            processedDocuments.add(document);
            log.info("Document processed and stored: {}", document.getOriginalFileName());
        } else {
            log.warn("Document processing failed: {}", document.getOriginalFileName());
        }
    }

    private String findRelevantContext(String question) {
        for (Document doc : processedDocuments) {
            if (doc.getSegments() != null) {
                for (DocumentSegment segment : doc.getSegments()) {
                    if (segment.getContent() != null && 
                        segment.getContent().toLowerCase().contains(question.toLowerCase())) {
                        return segment.getContent();
                    }
                }
            }
        }
        return "No specific context found for: " + question;
    }

    private List<ContextReference> findContextReferences(String context) {
        List<ContextReference> references = new ArrayList<>();
        if (context != null) {
            ContextReference ref = new ContextReference();
            ref.setDocumentTitle("Processed Document");
            ref.setSegmentContent(context.length() > 50 ? context.substring(0, 50) + "..." : context);
            ref.setSourceUrl("internal://processed-documents");
            ref.setRelevanceScore(0.8f);
            references.add(ref);
        }
        return references;
    }
}