package api.valorant.mappers;

import org.springframework.stereotype.Component;
import api.valorant.models.Skill;
import api.valorant.models.SkillDTO;

import java.util.List;

@Component
public class SkillMapper {
    private Skill mountSkill(SkillDTO skillDTO) {
        Skill skill = Skill.builder()
            .name(skillDTO.displayName())
            .slot(skillDTO.slot())
            .description(skillDTO.description())
            .build();

        return skill;
    }

    public List<Skill> abilitiesToSkillList(List<SkillDTO> listSkillDTO) {
        List<Skill> listSkills = listSkillDTO.stream()
            .map(this::mountSkill)
            .toList();

        return listSkills;
    }
}