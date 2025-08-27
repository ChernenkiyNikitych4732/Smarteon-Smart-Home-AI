package cz.smarteon.smart.home.ai.exception;

public class DocumentSegmentNotFoundException extends RuntimeException {
    public DocumentSegmentNotFoundException(String message) {
        super(message);
    }
    
    public DocumentSegmentNotFoundException(Long id) {
        super("Document segment not found with id: " + id);
    }
}