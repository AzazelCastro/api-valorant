package api.valorant.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "WeaponDataModel", description = "Modelo que encapsula os dados de uma arma do Valorant")
public class WeaponDataModel {

    @Schema(description = "Objeto que representa a arma", implementation = Weapon.class)
    private Weapon weapon;
}
