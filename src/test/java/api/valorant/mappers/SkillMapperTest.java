package api.valorant.mappers;

import org.junit.jupiter.api.Test;
import api.valorant.models.Skill;
import api.valorant.models.SkillDTO;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SkillMapperTest {

    private final SkillMapper mapper = new SkillMapper();

    @Test
    void abilitiesToSkillList_WhenSingleSkillDTO_Expect_SkillMapped() {
        SkillDTO dto = new SkillDTO("Cega inimigos", "Flash", "Q");

        List<Skill> skills = mapper.abilitiesToSkillList(List.of(dto));

        assertThat(skills).hasSize(1);
        Skill skill = skills.get(0);
        assertThat(skill.getName()).isEqualTo("Flash");
        assertThat(skill.getSlot()).isEqualTo("Q");
        assertThat(skill.getDescription()).isEqualTo("Cega inimigos");
    }

    @Test
    void abilitiesToSkillList_WhenMultipleSkillDTOs_Expect_AllMapped() {
        SkillDTO dto1 = new SkillDTO("Cria cortina de fumaça", "Smoke", "E");
        SkillDTO dto2 = new SkillDTO("Avança rapidamente", "Dash", "C");

        List<Skill> skills = mapper.abilitiesToSkillList(List.of(dto1, dto2));

        assertThat(skills).hasSize(2);

        Skill skill1 = skills.get(0);
        assertThat(skill1.getName()).isEqualTo("Smoke");
        assertThat(skill1.getSlot()).isEqualTo("E");
        assertThat(skill1.getDescription()).isEqualTo("Cria cortina de fumaça");

        Skill skill2 = skills.get(1);
        assertThat(skill2.getName()).isEqualTo("Dash");
        assertThat(skill2.getSlot()).isEqualTo("C");
        assertThat(skill2.getDescription()).isEqualTo("Avança rapidamente");
    }
}
