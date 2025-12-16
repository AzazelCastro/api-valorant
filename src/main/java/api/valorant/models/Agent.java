package api.valorant.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "Agent", description = "Representa um agente jogável do Valorant")
public class Agent {

    @Schema(description = "Identificador único do agente",
        example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID id;

    @Schema(description = "Nome do agente",
        example = "Phoenix")
    private String name;

    @Schema(description = "Lista de habilidades do agente",
        implementation = Skill.class,
        example = "[{\"name\":\"Flash\",\"description\":\"Cega inimigos\",\"slot\":\"Q\"}, {\"name\":\"Curveball\",\"description\":\"Lança uma bola curva de fogo\",\"slot\":\"E\"}]")
    private List<Skill> skills;
}
