package cz.smarteon.smart.home.ai.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<String> handleNotFound(NoHandlerFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("""
            {
                "error": "Endpoint not found",
                "message": "The requested endpoint does not exist",
                "path": "%s",
                "suggestions": [
                    "Check the URL for typos",
                    "See available endpoints at GET /api/v1",
                    "Consult API documentation"
                ]
            }
            """.formatted(ex.getRequestURL()));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleMethodNotAllowed(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body("""
            {
                "error": "Method not allowed",
                "message": "This endpoint requires a different HTTP method",
                "suggestions": [
                    "Check if you are using the correct HTTP method (GET, POST, etc.)",
                    "See endpoint details at GET %s",
                    "Use POST method for this endpoint"
                ]
            }
            """.formatted(ex.getParameter().getMethod().getName()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("""
            {
                "error": "Internal server error",
                "message": "An unexpected error occurred",
                "details": "%s"
            }
            """.formatted(ex.getMessage()));
    }
}