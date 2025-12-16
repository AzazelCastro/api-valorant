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
@Schema(name = "AllWeaponsDataModel", description = "Modelo que encapsula a lista de armas disponíveis no Valorant")
public class AllWeaponsDataModel {

    @Schema(description = "Lista de armas disponíveis",
        implementation = Weapon.class,
        example = "[{\"id\":\"550e8400-e29b-41d4-a716-446655440000\",\"name\":\"Vandal\",\"category\":\"Rifle\"}, {\"id\":\"550e8400-e29b-41d4-a716-446655440001\",\"name\":\"Classic\",\"category\":\"Pistol\"}]")
    private List<Weapon> weapons;
}
