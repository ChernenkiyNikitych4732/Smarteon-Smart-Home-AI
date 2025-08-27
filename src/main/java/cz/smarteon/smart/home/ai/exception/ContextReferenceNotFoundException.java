package cz.smarteon.smart.home.ai.exception;

public class ContextReferenceNotFoundException extends RuntimeException {
    public ContextReferenceNotFoundException(String message) {
        super(message);
    }
    
    public ContextReferenceNotFoundException(Long id) {
        super("Context reference not found with id: " + id);
    }
}