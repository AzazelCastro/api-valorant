package api.valorant.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SkillDTO (
    String description,
    String displayName,
    String slot
) {}