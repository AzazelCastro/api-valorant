package api.valorant.mappers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import api.valorant.models.Agent;
import api.valorant.models.AgentDTO;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Component
public class AgentMapper {
    private final SkillMapper skillMapper;

    private Agent mountAgent(AgentDTO agentDTO) {
        return Agent.builder()
            .id(UUID.fromString(agentDTO.uuid()))
            .name(agentDTO.displayName())
            .skills((skillMapper.abilitiesToSkillList(agentDTO.abilities())))
            .build();
    }

    public Agent agentDTOToAgent(AgentDTO agentDTO) {
        return mountAgent(agentDTO);
    }

    public List<Agent> agentDTOListToAgents(List<AgentDTO> dtos) {
        return dtos.stream()
            .map(this::mountAgent)
            .toList();
    }

}
