package api.valorant.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WeaponDTO(
    String uuid,
    String displayName,
    String category
) {}
