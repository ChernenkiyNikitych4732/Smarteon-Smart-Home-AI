package cz.smarteon.smart.home.ai.exception;

public class FeedbackAlreadyExistException extends RuntimeException {
    public FeedbackAlreadyExistException(String message) {
        super(message);
    }

    public FeedbackAlreadyExistException(Long id) {
        super("Feedback already exist with id: " + id);
    }
}