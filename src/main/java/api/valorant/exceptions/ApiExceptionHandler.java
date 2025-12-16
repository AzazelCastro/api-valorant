package api.valorant.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoHandlerFound(
        HttpServletRequest request
    ) {
        String message = "O recurso solicitado não existe";

        ErrorResponse response = ErrorResponse.builder()
            .status(HttpStatus.NOT_FOUND.value())
            .statusText(HttpStatus.NOT_FOUND.getReasonPhrase())
            .message(message)
            .path(request.getRequestURI())
            .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatch(
        MethodArgumentTypeMismatchException ex,
        HttpServletRequest request
    ) {
        String message = "O valor informado para: '" + ex.getName() + "' é inválido";

        ErrorResponse response = ErrorResponse.builder()
            .path(request.getRequestURI())
            .method(request.getMethod())
            .status(HttpStatus.BAD_REQUEST.value())
            .statusText(HttpStatus.BAD_REQUEST.getReasonPhrase())
            .message(message)
            .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<ErrorResponse> handleHttpClientError(
        HttpClientErrorException ex,
        HttpServletRequest request
    ) {
        ErrorResponse response = ErrorResponse.builder()
            .path(request.getRequestURI())
            .method(request.getMethod())
            .status(ex.getStatusCode().value())
            .statusText(ex.getStatusText())
            .message(ex.getMessage())
            .build();

        return ResponseEntity.status(ex.getStatusCode()).body(response);
    }
}
