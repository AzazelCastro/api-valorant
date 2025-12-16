package api.valorant.mappers;

import org.springframework.stereotype.Component;
import api.valorant.models.Weapon;
import api.valorant.models.WeaponDTO;

import java.util.List;
import java.util.UUID;

@Component
public class WeaponMapper {

    private Weapon mountWeapon(WeaponDTO dto) {
        return Weapon.builder()
            .id(UUID.fromString(dto.uuid()))
            .name(dto.displayName())
            .category(dto.category().contains("::")
                ? dto.category().split("::")[1]
                : dto.category())
            .build();
    }

    public Weapon weaponDTOToWeapon(WeaponDTO dto) {
        return mountWeapon(dto);
    }

    public List<Weapon> weaponDTOListToWeapons(List<WeaponDTO> dtos) {
        return dtos.stream()
            .map(this::mountWeapon)
            .toList();
    }
}
