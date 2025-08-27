package cz.smarteon.smart.home.ai.exception;

public class ContextReferenceAlreadyExistException extends RuntimeException {
    public ContextReferenceAlreadyExistException(String message) {
        super(message);
    }

    public ContextReferenceAlreadyExistException(Long id) {
        super("Context reference exist with id: " + id);
    }
}