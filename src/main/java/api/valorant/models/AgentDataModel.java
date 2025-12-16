package api.valorant.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "AgentDataModel", description = "Modelo que encapsula os dados de um agente do Valorant")
public class AgentDataModel {

    @Schema(
        description = "Objeto que representa o agente",
        implementation = Agent.class,
        example = "{\"id\":\"550e8400-e29b-41d4-a716-446655440000\",\"name\":\"Phoenix\",\"skills\":[{\"name\":\"Flash\",\"description\":\"Cega inimigos\",\"slot\":\"Q\"}]}"
    )
    private Agent agent;
}
