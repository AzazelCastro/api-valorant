package api.valorant.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AgentDTO(
    String uuid,
    String displayName,
    List<SkillDTO> abilities
) {}
