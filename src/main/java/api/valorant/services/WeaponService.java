package api.valorant.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import api.valorant.mappers.WeaponMapper;
import api.valorant.models.AllWeaponsDataModel;
import api.valorant.models.Weapon;
import api.valorant.models.WeaponDTO;
import api.valorant.models.WeaponDataModel;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class WeaponService {
    @Value("${valorant.api.url.base}weapons/")
    String baseUrl;

    private final RestTemplate restTemplate;
    private final WeaponMapper weaponMapper;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public WeaponDataModel getWeaponById(UUID id) {
        String finalUrl = baseUrl + id;
        Map<String, Object> response = restTemplate.getForObject(finalUrl, Map.class);

        WeaponDTO weaponDTO = objectMapper.convertValue(response.get("data"), WeaponDTO.class);
        Weapon weapon = weaponMapper.weaponDTOToWeapon(weaponDTO);

        return new WeaponDataModel(weapon);
    }

    public AllWeaponsDataModel getAllWeapons() {
        Map<String, Object> response = restTemplate.getForObject(baseUrl, Map.class);

        List<WeaponDTO> weaponDTOS = objectMapper.convertValue(
            response.get("data"),
            new TypeReference<List<WeaponDTO>>() {}
        );

        List<Weapon> weapons = weaponMapper.weaponDTOListToWeapons(weaponDTOS);

        return new AllWeaponsDataModel(weapons);
    }
}
