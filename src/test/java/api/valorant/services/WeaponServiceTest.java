package api.valorant.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import api.valorant.mappers.WeaponMapper;
import api.valorant.models.AllWeaponsDataModel;
import api.valorant.models.Weapon;
import api.valorant.models.WeaponDTO;
import api.valorant.models.WeaponDataModel;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WeaponServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private WeaponMapper weaponMapper;

    @InjectMocks
    private WeaponService weaponService;

    private final String baseUrl = "http://fake-api/weapons/";

    @BeforeEach
    void setup() {
        weaponService.baseUrl = baseUrl;
    }

    @Test
    void getAllWeapons_WhenApiReturnsData_Expect_AllWeaponsDataModel() {
        String uuidStr = UUID.randomUUID().toString();
        WeaponDTO dto = new WeaponDTO(uuidStr, "Vandal", "Rifle");
        Weapon expectedWeapon = new Weapon(UUID.fromString(uuidStr), "Vandal", "Rifle");

        Map<String, Object> response = Map.of("data", List.of(
            Map.of("uuid", dto.uuid(), "displayName", dto.displayName(), "category", dto.category())
        ));

        when(restTemplate.getForObject(baseUrl, Map.class)).thenReturn(response);
        when(weaponMapper.weaponDTOListToWeapons(anyList())).thenReturn(List.of(expectedWeapon));

        AllWeaponsDataModel result = weaponService.getAllWeapons();

        assertNotNull(result);
        assertEquals(1, result.getWeapons().size());
        assertSame(expectedWeapon, result.getWeapons().get(0));

        verify(restTemplate, times(1)).getForObject(baseUrl, Map.class);
        verify(weaponMapper, times(1)).weaponDTOListToWeapons(anyList());
    }

    @Test
    void getAllWeapons_WhenApiReturnsNotFound_Expect_Exception() {
        when(restTemplate.getForObject(baseUrl, Map.class))
            .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        assertThrows(HttpClientErrorException.class, () -> weaponService.getAllWeapons());

        verify(restTemplate, times(1)).getForObject(baseUrl, Map.class);
        verify(weaponMapper, never()).weaponDTOListToWeapons(anyList());
    }

    @Test
    void getWeaponById_WhenApiReturnsData_Expect_WeaponDataModel() {
        UUID id = UUID.randomUUID();
        WeaponDTO dto = new WeaponDTO(id.toString(), "Phantom", "Rifle");
        Weapon expectedWeapon = new Weapon(id, "Phantom", "Rifle");

        Map<String, Object> response = Map.of("data",
            Map.of("uuid", dto.uuid(), "displayName", dto.displayName(), "category", dto.category())
        );

        when(restTemplate.getForObject(baseUrl + id, Map.class)).thenReturn(response);
        when(weaponMapper.weaponDTOToWeapon(dto)).thenReturn(expectedWeapon);

        WeaponDataModel result = weaponService.getWeaponById(id);

        assertNotNull(result);
        assertSame(expectedWeapon, result.getWeapon());

        verify(restTemplate, times(1)).getForObject(baseUrl + id, Map.class);
        verify(weaponMapper, times(1)).weaponDTOToWeapon(dto);
    }

    @Test
    void getWeaponById_WhenApiReturnsNotFound_Expect_Exception() {
        UUID id = UUID.randomUUID();

        when(restTemplate.getForObject(baseUrl + id, Map.class))
            .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        assertThrows(HttpClientErrorException.class, () -> weaponService.getWeaponById(id));

        verify(restTemplate, times(1)).getForObject(baseUrl + id, Map.class);
        verify(weaponMapper, never()).weaponDTOToWeapon(any());
    }
}
