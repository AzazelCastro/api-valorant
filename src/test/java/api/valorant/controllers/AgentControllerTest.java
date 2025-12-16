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
import api.valorant.models.Agent;
import api.valorant.models.AgentDataModel;
import api.valorant.models.AllAgentsDataModel;
import api.valorant.services.AgentService;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class AgentControllerTest {

    @Mock
    private AgentService agentService;

    @InjectMocks
    private AgentController agentController;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(agentController)
            .setControllerAdvice(new ApiExceptionHandler())
            .build();
    }

    @Test
    void getAllAgents_WhenAgentsExist_Expect_ReturnList() throws Exception {
        Agent agent = Agent.builder()
            .id(UUID.randomUUID())
            .name("Gekko")
            .skills(List.of())
            .build();

        when(agentService.getAllAgents()).thenReturn(new AllAgentsDataModel(List.of(agent)));

        mockMvc.perform(get("/api/valorant/agents")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.agents", hasSize(1)))
            .andExpect(jsonPath("$.agents[0].name").value("Gekko"));
    }

    @Test
    void getAllAgents_WhenNoAgents_Expect_NotFound() throws Exception {
        when(agentService.getAllAgents())
            .thenThrow(HttpClientErrorException.create(
                HttpStatus.NOT_FOUND,
                "Not Found",
                null,
                null,
                null
            ));

        mockMvc.perform(get("/api/valorant/agents")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.statusText").value("Not Found"))
            .andExpect(jsonPath("$.message").exists())
            .andExpect(jsonPath("$.path").value("/api/valorant/agents"))
            .andExpect(jsonPath("$.method").value("GET"));
    }

    @Test
    void getAgentById_WhenAgentExists_Expect_ReturnAgent() throws Exception {
        UUID id = UUID.randomUUID();
        Agent agent = Agent.builder()
            .id(id)
            .name("Sage")
            .skills(List.of())
            .build();

        when(agentService.getAgentById(id)).thenReturn(new AgentDataModel(agent));

        mockMvc.perform(get("/api/valorant/agents/id/{id}", id)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.agent.id").value(id.toString()))
            .andExpect(jsonPath("$.agent.name").value("Sage"));
    }

    @Test
    void getAgentById_WhenInvalidUUID_Expect_BadRequest() throws Exception {
        String invalidId = "not-a-uuid";

        mockMvc.perform(get("/api/valorant/agents/id/{id}", invalidId)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.statusText").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("O valor informado para: 'id' é inválido"))
            .andExpect(jsonPath("$.path").value("/api/valorant/agents/id/" + invalidId))
            .andExpect(jsonPath("$.method").value("GET"));
    }

    @Test
    void getAgentById_WhenAgentDoesNotExist_Expect_NotFound() throws Exception {
        UUID id = UUID.randomUUID();
        when(agentService.getAgentById(id))
            .thenThrow(HttpClientErrorException.create(
                HttpStatus.NOT_FOUND,
                "Not Found",
                null,
                null,
                null
            ));

        mockMvc.perform(get("/api/valorant/agents/id/{id}", id)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.statusText").value("Not Found"))
            .andExpect(jsonPath("$.message").exists())
            .andExpect(jsonPath("$.path").value("/api/valorant/agents/id/" + id))
            .andExpect(jsonPath("$.method").value("GET"));
    }

}
