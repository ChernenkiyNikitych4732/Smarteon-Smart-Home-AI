package cz.smarteon.smart.home.ai.exception;

public class QueryResponseNotFoundException extends RuntimeException {
    public QueryResponseNotFoundException(String message) {
        super(message);
    }
    
    public QueryResponseNotFoundException(Long id) {
        super("Query response not found with id: " + id);
    }
}