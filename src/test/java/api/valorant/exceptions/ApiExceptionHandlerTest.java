package api.valorant.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ApiExceptionHandlerTest {

    private ApiExceptionHandler handler;
    private HttpServletRequest request;

    @BeforeEach
    void setup() {
        handler = new ApiExceptionHandler();
        request = mock(HttpServletRequest.class);
        when(request.getRequestURI()).thenReturn("/test");
        when(request.getMethod()).thenReturn("GET");
    }

    @Test
    void handleNoHandlerFound_WhenResourceMissing_Expect_NotFound() {
        NoHandlerFoundException ex = new NoHandlerFoundException("GET", "/test", null);

        ResponseEntity<ErrorResponse> response = handler.handleNoHandlerFound(request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        ErrorResponse body = response.getBody();
        assertThat(body.getStatus()).isEqualTo(404);
        assertThat(body.getStatusText()).isEqualTo("Not Found");
        assertThat(body.getMessage()).isEqualTo("O recurso solicitado não existe");
        assertThat(body.getPath()).isEqualTo("/test");
    }

    @Test
    void handleMethodArgumentTypeMismatch_WhenInvalidParameter_Expect_BadRequest() {
        MethodArgumentTypeMismatchException ex =
            new MethodArgumentTypeMismatchException("value", String.class, "id", null, new IllegalArgumentException());

        ResponseEntity<ErrorResponse> response = handler.handleMethodArgumentTypeMismatch(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        ErrorResponse body = response.getBody();
        assertThat(body.getStatus()).isEqualTo(400);
        assertThat(body.getStatusText()).isEqualTo("Bad Request");
        assertThat(body.getMessage()).contains("id");
        assertThat(body.getPath()).isEqualTo("/test");
        assertThat(body.getMethod()).isEqualTo("GET");
    }

    @Test
    void handleHttpClientError_WhenClientErrorOccurs_Expect_StatusAndMessageFromException() {
        HttpClientErrorException ex = HttpClientErrorException.create(
            HttpStatus.FORBIDDEN, "Forbidden", null, null, null);

        ResponseEntity<ErrorResponse> response = handler.handleHttpClientError(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
        ErrorResponse body = response.getBody();
        assertThat(body.getStatus()).isEqualTo(403);
        assertThat(body.getStatusText()).isEqualTo("Forbidden");
        assertThat(body.getMessage()).contains("403 Forbidden");
        assertThat(body.getPath()).isEqualTo("/test");
        assertThat(body.getMethod()).isEqualTo("GET");
    }
}
