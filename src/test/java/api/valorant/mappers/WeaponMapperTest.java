package api.valorant.mappers;

import org.junit.jupiter.api.Test;
import api.valorant.models.Weapon;
import api.valorant.models.WeaponDTO;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class WeaponMapperTest {

    private final WeaponMapper mapper = new WeaponMapper();

    @Test
    void weaponDTOToWeapon_WhenCategoryContainsSeparator_Expect_CategoryAfterSeparator() {
        WeaponDTO dto = new WeaponDTO(
            UUID.randomUUID().toString(),
            "Vandal",
            "Weapon::Rifle"
        );

        Weapon weapon = mapper.weaponDTOToWeapon(dto);

        assertThat(weapon.getId()).isEqualTo(UUID.fromString(dto.uuid()));
        assertThat(weapon.getName()).isEqualTo("Vandal");
        assertThat(weapon.getCategory()).isEqualTo("Rifle");
    }

    @Test
    void weaponDTOToWeapon_WhenCategoryWithoutSeparator_Expect_CategoryAsIs() {
        WeaponDTO dto = new WeaponDTO(
            UUID.randomUUID().toString(),
            "Classic",
            "Pistol"
        );

        Weapon weapon = mapper.weaponDTOToWeapon(dto);

        assertThat(weapon.getCategory()).isEqualTo("Pistol");
    }

    @Test
    void weaponDTOListToWeapons_WhenMultipleDTOs_Expect_ListMapped() {
        WeaponDTO dto1 = new WeaponDTO(UUID.randomUUID().toString(), "Vandal", "Weapon::Rifle");
        WeaponDTO dto2 = new WeaponDTO(UUID.randomUUID().toString(), "Classic", "Pistol");

        List<Weapon> weapons = mapper.weaponDTOListToWeapons(List.of(dto1, dto2));

        assertThat(weapons).hasSize(2);
        assertThat(weapons.get(0).getName()).isEqualTo("Vandal");
        assertThat(weapons.get(1).getName()).isEqualTo("Classic");
    }
}
