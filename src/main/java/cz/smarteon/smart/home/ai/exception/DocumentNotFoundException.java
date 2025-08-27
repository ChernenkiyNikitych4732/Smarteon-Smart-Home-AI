package cz.smarteon.smart.home.ai.exception;

public class DocumentNotFoundException extends RuntimeException {
    public DocumentNotFoundException(String message) {
        super(message);
    }
    
    public DocumentNotFoundException(Long id) {
        super("Document not found with id: " + id);
    }
}