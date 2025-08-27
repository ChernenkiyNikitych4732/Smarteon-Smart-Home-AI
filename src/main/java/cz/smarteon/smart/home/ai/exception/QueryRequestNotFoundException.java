package cz.smarteon.smart.home.ai.exception;

public class QueryRequestNotFoundException extends RuntimeException {
    public QueryRequestNotFoundException(String message) {
        super(message);
    }
    
    public QueryRequestNotFoundException(Long id) {
        super("Query request not found with id: " + id);
    }
}