package api.valorant.exceptions;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Builder
@Schema(name = "ErrorResponse", description = "Resposta padrão para erros da API Valorant")
public class ErrorResponse {

    @Schema(description = "Caminho da requisição que gerou o erro", example = "/valorant/agents/123")
    private String path;

    @Schema(description = "Método HTTP da requisição", example = "GET")
    private String method;

    @Schema(description = "Código HTTP do erro", example = "404")
    private int status;

    @Schema(description = "Texto do status HTTP", example = "Not Found")
    private String statusText;

    @Schema(description = "Mensagem explicando o erro", example = "Agente não encontrado")
    private String message;
}
