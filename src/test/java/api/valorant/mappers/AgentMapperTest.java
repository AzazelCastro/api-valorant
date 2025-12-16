package api.valorant.mappers;

import org.junit.jupiter.api.Test;
import api.valorant.models.Agent;
import api.valorant.models.AgentDTO;
import api.valorant.models.SkillDTO;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class AgentMapperTest {

    private final SkillMapper skillMapper = new SkillMapper();
    private final AgentMapper mapper = new AgentMapper(skillMapper);

    @Test
    void agentDTOToAgent_WhenValidDTO_Expect_AgentMapped() {
        AgentDTO dto = new AgentDTO(
            UUID.randomUUID().toString(),
            "Phoenix",
            List.of(new SkillDTO("Cega inimigos", "Flash", "Q"))
        );

        Agent agent = mapper.agentDTOToAgent(dto);

        assertThat(agent.getId()).isEqualTo(UUID.fromString(dto.uuid()));
        assertThat(agent.getName()).isEqualTo("Phoenix");
        assertThat(agent.getSkills()).hasSize(1);

        assertThat(agent.getSkills().get(0).getName()).isEqualTo("Flash");
        assertThat(agent.getSkills().get(0).getSlot()).isEqualTo("Q");
        assertThat(agent.getSkills().get(0).getDescription()).isEqualTo("Cega inimigos");
    }

    @Test
    void agentDTOListToAgents_WhenMultipleDTOs_Expect_AllMapped() {
        AgentDTO dto1 = new AgentDTO(UUID.randomUUID().toString(), "Phoenix",
            List.of(new SkillDTO("Cega inimigos", "Flash", "Q")));
        AgentDTO dto2 = new AgentDTO(UUID.randomUUID().toString(), "Jett",
            List.of(new SkillDTO("Avança rapidamente", "Dash", "C")));

        List<Agent> agents = mapper.agentDTOListToAgents(List.of(dto1, dto2));

        assertThat(agents).hasSize(2);
        assertThat(agents.get(0).getName()).isEqualTo("Phoenix");
        assertThat(agents.get(1).getName()).isEqualTo("Jett");

        assertThat(agents.get(0).getSkills().get(0).getName()).isEqualTo("Flash");
        assertThat(agents.get(0).getSkills().get(0).getSlot()).isEqualTo("Q");
        assertThat(agents.get(0).getSkills().get(0).getDescription()).isEqualTo("Cega inimigos");

        assertThat(agents.get(1).getSkills().get(0).getName()).isEqualTo("Dash");
        assertThat(agents.get(1).getSkills().get(0).getSlot()).isEqualTo("C");
        assertThat(agents.get(1).getSkills().get(0).getDescription()).isEqualTo("Avança rapidamente");
    }
}
