package api.valorant.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "AllAgentsDataModel", description = "Modelo que encapsula a lista de agentes disponíveis no Valorant")
public class AllAgentsDataModel {

    @Schema(
        description = "Lista de agentes disponíveis",
        implementation = Agent.class,
        example = "[{\"id\":\"550e8400-e29b-41d4-a716-446655440000\",\"name\":\"Phoenix\",\"skills\":[{\"name\":\"Flash\",\"description\":\"Cega inimigos\",\"slot\":\"Q\"}]}, {\"id\":\"550e8400-e29b-41d4-a716-446655440001\",\"name\":\"Jett\",\"skills\":[{\"name\":\"Dash\",\"description\":\"Avança rapidamente\",\"slot\":\"C\"}]}]"
    )
    private List<Agent> agents;
}
