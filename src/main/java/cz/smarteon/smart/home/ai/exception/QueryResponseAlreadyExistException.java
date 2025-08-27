package cz.smarteon.smart.home.ai.exception;

public class QueryResponseAlreadyExistException extends RuntimeException {
    public QueryResponseAlreadyExistException(String message) {
        super(message);
    }
    
    public QueryResponseAlreadyExistException(Long id) {
        super("Query response exits with id: " + id);
    }
}