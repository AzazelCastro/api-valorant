package api.valorant.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.UUID;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Weapon", description = "Representa uma arma do jogo Valorant")
public class Weapon {

    @Schema(description = "Identificador único da arma",
        example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID id;

    @Schema(description = "Nome da arma",
        example = "Vandal")
    private String name;

    @Schema(description = "Categoria da arma",
        example = "Rifle")
    private String category;
}
