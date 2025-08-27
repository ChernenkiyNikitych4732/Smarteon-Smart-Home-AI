package cz.smarteon.smart.home.ai.exception;

public class QueryRequestAlreadyExistException extends RuntimeException {
    public QueryRequestAlreadyExistException(String message) {
        super(message);
    }

    public QueryRequestAlreadyExistException(Long id) {
        super("Query request already exist with id: " + id);
    }
}