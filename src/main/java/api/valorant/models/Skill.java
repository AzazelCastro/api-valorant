package api.valorant.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "Skill", description = "Representa uma habilidade de um agente do Valorant")
public class Skill {

    @Schema(description = "Nome da habilidade", example = "Flash")
    private String name;

    @Schema(description = "Descrição da habilidade", example = "Cega inimigos por alguns segundos")
    private String description;

    @Schema(description = "Slot da habilidade (tecla associada)", example = "Q")
    private String slot;
}
