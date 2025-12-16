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
import api.valorant.mappers.AgentMapper;
import api.valorant.models.Agent;
import api.valorant.models.AgentDTO;
import api.valorant.models.AgentDataModel;
import api.valorant.models.AllAgentsDataModel;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgentServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private AgentMapper agentMapper;

    @InjectMocks
    private AgentService agentService;

    private final String baseUrl = "http://fake-api/agents/";

    @BeforeEach
    void setup() {
        agentService.baseUrl = baseUrl;
    }

    @Test
    void getAllAgents_WhenApiReturnsData_Expect_AllAgentsDataModel() {
        String uuidStr = UUID.randomUUID().toString();
        AgentDTO dto = new AgentDTO(uuidStr, "Sage", List.of());
        Agent expectedAgent = new Agent(UUID.fromString(uuidStr), "Sage", List.of());

        Map<String, Object> response = Map.of("data", List.of(
            Map.of("uuid", dto.uuid(), "displayName", dto.displayName(), "abilities", dto.abilities())
        ));

        when(restTemplate.getForObject(baseUrl, Map.class)).thenReturn(response);
        when(agentMapper.agentDTOListToAgents(anyList())).thenReturn(List.of(expectedAgent));

        AllAgentsDataModel result = agentService.getAllAgents();

        assertNotNull(result);
        assertEquals(1, result.getAgents().size());
        assertSame(expectedAgent, result.getAgents().get(0));

        verify(restTemplate, times(1)).getForObject(baseUrl, Map.class);
        verify(agentMapper, times(1)).agentDTOListToAgents(anyList());
    }

    @Test
    void getAllAgents_WhenApiReturnsNotFound_Expect_Exception() {
        when(restTemplate.getForObject(baseUrl, Map.class))
            .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        assertThrows(HttpClientErrorException.class, () -> agentService.getAllAgents());

        verify(restTemplate, times(1)).getForObject(baseUrl, Map.class);
        verify(agentMapper, never()).agentDTOListToAgents(anyList());
    }

    @Test
    void getAgentById_WhenApiReturnsData_Expect_AgentDataModel() {
        UUID id = UUID.randomUUID();
        AgentDTO dto = new AgentDTO(id.toString(), "Gekko", List.of());
        Agent expectedAgent = new Agent(id, "Gekko", List.of());

        Map<String, Object> response = Map.of("data",
            Map.of("uuid", dto.uuid(), "displayName", dto.displayName(), "abilities", dto.abilities())
        );

        when(restTemplate.getForObject(baseUrl + id, Map.class)).thenReturn(response);
        when(agentMapper.agentDTOToAgent(dto)).thenReturn(expectedAgent);

        AgentDataModel result = agentService.getAgentById(id);

        assertNotNull(result);
        assertSame(expectedAgent, result.getAgent());

        verify(restTemplate, times(1)).getForObject(baseUrl + id, Map.class);
        verify(agentMapper, times(1)).agentDTOToAgent(dto);
    }

    @Test
    void getAgentById_WhenApiReturnsNotFound_Expect_Exception() {
        UUID id = UUID.randomUUID();

        when(restTemplate.getForObject(baseUrl + id, Map.class))
            .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        assertThrows(HttpClientErrorException.class, () -> agentService.getAgentById(id));

        verify(restTemplate, times(1)).getForObject(baseUrl + id, Map.class);
        verify(agentMapper, never()).agentDTOToAgent(any());
    }
}
