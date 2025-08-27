package cz.smarteon.smart.home.ai.exception;

public class DocumentAlreadyExistException extends RuntimeException {
    public DocumentAlreadyExistException(String message) {
        super(message);
    }

    public DocumentAlreadyExistException(Long id) {
        super("Document already exists with id: " + id);
    }
}