package cz.smarteon.smart.home.ai.exception;

public class FeedbackNotFoundException extends RuntimeException {
    public FeedbackNotFoundException(String message) {
        super(message);
    }
    
    public FeedbackNotFoundException(Long id) {
        super("Feedback not found with id: " + id);
    }
}