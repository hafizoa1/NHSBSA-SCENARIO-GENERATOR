package com.nhsbsa.scenariogenerator.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhsbsa.scenariogenerator.model.Scenario;
import com.nhsbsa.scenariogenerator.model.ScenarioRequestDTO;
import com.nhsbsa.scenariogenerator.model.ScenarioResponseDTO;
import com.nhsbsa.scenariogenerator.service.ScenarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(ScenarioController.class)
class ScenarioControllerTest extends ControllerHelper {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ScenarioService scenarioService;


    @Test
    void testGenerateScenario_ValidRequest_Returns200() {
        // Given
        ScenarioRequestDTO request = createValidRequest();
        ScenarioResponseDTO mockResponse = createMockResponse(request);

        when(scenarioService.generateScenario(any(ScenarioRequestDTO.class)))
                .thenReturn(ResponseEntity.ok(mockResponse));

        // When
        MvcResult response = whenPostRequestIsMade(request);

        // Then
        thenResponseIsOk(response);
        thenResponseContainsValidScenario(response, request);
    }

    @Test
    void testGenerateScenario_NullTechnology_Returns400() {

        // When
        MvcResult response = whenBadPostRequestIsMade(createJsonWithNullTechnology());

        // Then
        thenResponseIsBadRequest(response);
        thenErrorMessageIs(response, "technology", "Technology is required");
    }

    @Test
    void testGenerateScenario_NullRole_Returns400() {
        // When
        MvcResult response = whenBadPostRequestIsMade(createJsonWithNullRole());

        // Then
        thenResponseIsBadRequest(response);
        thenErrorMessageIs(response, "role", "Role is required");
    }

    @Test
    void testGenerateScenario_NullEnvironment_Returns400() {
        // When
        MvcResult response = whenBadPostRequestIsMade(createJsonWithNullEnvironment());

        // Then
        thenResponseIsBadRequest(response);
        thenErrorMessageIs(response, "environment", "Environment is required");
    }

    @Test
    void testGenerateScenario_EmptyBody_Returns400() {
        // When
        MvcResult response = whenBadPostRequestIsMade("{}");

        // Then
        thenResponseIsBadRequest(response);
    }

    //Data Creation
    private ScenarioRequestDTO createValidRequest() {
        ScenarioRequestDTO request = new ScenarioRequestDTO();
        request.setTechnology("Cloud Computing");
        request.setRole("System Administrator");
        request.setEnvironment("Production");
        return request;
    }

    private ScenarioResponseDTO createMockResponse(ScenarioRequestDTO request) {
        Scenario mockScenario = Scenario.builder()
                .challenge("System performance is severely degraded")
                .incident("Users unable to access critical systems")
                .troubleShooting("Check system logs for error messages")
                .build();

        ScenarioResponseDTO mockResponse = new ScenarioResponseDTO(request);
        mockResponse.setScenario(mockScenario);
        return mockResponse;
    }

    private String createJsonWithNullTechnology() {
        return """
            {
                "technology": null,
                "role": "System Administrator",
                "environment": "Production"
            }
            """;
    }

    private String createJsonWithNullRole() {
        return """
            {
                "technology": "Cloud Computing",
                "role": null,
                "environment": "Production"
            }
            """;
    }

    private String createJsonWithNullEnvironment() {
        return """
            {
                "technology": "Cloud Computing",
                "role": "System Administrator",
                "environment": null
            }
            """;
    }

}