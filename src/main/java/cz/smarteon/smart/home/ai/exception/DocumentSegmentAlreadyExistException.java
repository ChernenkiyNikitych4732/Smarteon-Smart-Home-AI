package cz.smarteon.smart.home.ai.exception;

public class DocumentSegmentAlreadyExistException extends RuntimeException {
    public DocumentSegmentAlreadyExistException(String message) {
        super(message);
    }

    public DocumentSegmentAlreadyExistException(Long id) {
        super("Document segment already exist with id: " + id);
    }
}