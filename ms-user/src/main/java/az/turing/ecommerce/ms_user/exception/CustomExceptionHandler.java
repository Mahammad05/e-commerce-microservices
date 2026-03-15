package az.turing.ecommerce.ms_user.exception;

import az.turing.ecommerce.ms_user.model.ServiceResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ServiceResponse<Void>> handleUserNotFoundException(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                ServiceResponse.createErrorResponse(
                        String.valueOf(HttpStatus.NOT_FOUND),
                        "INTERNAL",
                        ex.getMessage()
                )
        );
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ServiceResponse<Void>> handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                ServiceResponse.createErrorResponse(
                        String.valueOf(HttpStatus.CONFLICT),
                        "INTERNAL",
                        ex.getMessage()
                )
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ServiceResponse<Void>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String validationMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ServiceResponse.createErrorResponse(
                        String.valueOf(HttpStatus.BAD_REQUEST),
                        "VALIDATION",
                        validationMessage
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ServiceResponse<Void>> handleException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ServiceResponse.createErrorResponse(
                        String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR),
                        "INTERNAL",
                        ex.getMessage())
                );
    }

}
