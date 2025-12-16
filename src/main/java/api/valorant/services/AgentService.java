package api.valorant.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import api.valorant.mappers.AgentMapper;
import api.valorant.models.Agent;
import api.valorant.models.AgentDTO;
import api.valorant.models.AgentDataModel;
import api.valorant.models.AllAgentsDataModel;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AgentService {
    private final RestTemplate restTemplate;
    private final AgentMapper agentMapper;

    @Value("${valorant.api.url.base}agents/")
    String baseUrl;

    public AllAgentsDataModel getAllAgents() {
        Map<String, Object> response = restTemplate.getForObject(baseUrl, Map.class);

        List<AgentDTO> agentDTOs = new ObjectMapper().convertValue(
            response.get("data"),
            new TypeReference<List<AgentDTO>>() {}
        );
        List<Agent> allAgents = agentMapper.agentDTOListToAgents(agentDTOs);

        return new AllAgentsDataModel(allAgents);
    }

    public AgentDataModel getAgentById(UUID id) {
        String finalUrl = baseUrl + id;

        Map<String, Object> response = restTemplate.getForObject(finalUrl, Map.class);

        AgentDTO agentDTO = new ObjectMapper().convertValue(
            response.get("data"),
            AgentDTO.class
        );
        Agent agent = agentMapper.agentDTOToAgent(agentDTO);

        return new AgentDataModel(agent);
    }
}
