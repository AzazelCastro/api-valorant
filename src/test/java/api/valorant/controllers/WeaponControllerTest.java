package api.valorant.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.HttpClientErrorException;
import api.valorant.exceptions.ApiExceptionHandler;
import api.valorant.models.Weapon;
import api.valorant.models.WeaponDataModel;
import api.valorant.models.AllWeaponsDataModel;
import api.valorant.services.WeaponService;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class WeaponControllerTest {

    @Mock
    private WeaponService weaponService;

    @InjectMocks
    private WeaponController weaponController;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(weaponController)
            .setControllerAdvice(new ApiExceptionHandler())
            .build();
    }

    @Test
    void getAllWeapons_WhenWeaponsExist_Expect_ReturnList() throws Exception {
        Weapon weapon = Weapon.builder()
            .id(UUID.randomUUID())
            .name("Vandal")
            .category("Rifle")
            .build();

        when(weaponService.getAllWeapons()).thenReturn(new AllWeaponsDataModel(List.of(weapon)));

        mockMvc.perform(get("/api/valorant/weapons")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.weapons", hasSize(1)))
            .andExpect(jsonPath("$.weapons[0].name").value("Vandal"))
            .andExpect(jsonPath("$.weapons[0].category").value("Rifle"));
    }

    @Test
    void getAllWeapons_WhenNoWeapons_Expect_NotFound() throws Exception {
        when(weaponService.getAllWeapons())
            .thenThrow(HttpClientErrorException.create(
                HttpStatus.NOT_FOUND,
                "Not Found",
                null,
                null,
                null
            ));

        mockMvc.perform(get("/api/valorant/weapons")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.statusText").value("Not Found"))
            .andExpect(jsonPath("$.message").exists())
            .andExpect(jsonPath("$.path").value("/api/valorant/weapons"))
            .andExpect(jsonPath("$.method").value("GET"));
    }

    @Test
    void getWeaponById_WhenWeaponExists_Expect_ReturnWeapon() throws Exception {
        UUID id = UUID.randomUUID();
        Weapon weapon = Weapon.builder()
            .id(id)
            .name("Operator")
            .category("Sniper")
            .build();

        when(weaponService.getWeaponById(id)).thenReturn(new WeaponDataModel(weapon));

        mockMvc.perform(get("/api/valorant/weapons/id/{id}", id)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.weapon.id").value(id.toString()))
            .andExpect(jsonPath("$.weapon.name").value("Operator"))
            .andExpect(jsonPath("$.weapon.category").value("Sniper"));
    }

    @Test
    void getWeaponById_WhenInvalidUUID_Expect_BadRequest() throws Exception {
        String invalidId = "not-a-uuid";

        mockMvc.perform(get("/api/valorant/weapons/id/{id}", invalidId)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.statusText").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("O valor informado para: 'id' é inválido"))
            .andExpect(jsonPath("$.path").value("/api/valorant/weapons/id/" + invalidId))
            .andExpect(jsonPath("$.method").value("GET"));
    }

    @Test
    void getWeaponById_WhenWeaponDoesNotExist_Expect_NotFound() throws Exception {
        UUID id = UUID.randomUUID();
        when(weaponService.getWeaponById(id))
            .thenThrow(HttpClientErrorException.create(
                HttpStatus.NOT_FOUND,
                "Not Found",
                null,
                null,
                null
            ));

        mockMvc.perform(get("/api/valorant/weapons/id/{id}", id)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.statusText").value("Not Found"))
            .andExpect(jsonPath("$.message").exists())
            .andExpect(jsonPath("$.path").value("/api/valorant/weapons/id/" + id))
            .andExpect(jsonPath("$.method").value("GET"));
    }
}
