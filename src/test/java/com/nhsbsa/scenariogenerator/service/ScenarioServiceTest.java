package com.nhsbsa.scenariogenerator.service;

import com.nhsbsa.scenariogenerator.model.Scenario;
import com.nhsbsa.scenariogenerator.model.ScenarioRequestDTO;
import com.nhsbsa.scenariogenerator.model.ScenarioResponseDTO;
import com.nhsbsa.scenariogenerator.utils.Data;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ScenarioServiceTest {

    private ScenarioService scenarioService;

    @BeforeEach
    void setUp() {
        scenarioService = new ScenarioService();
    }

    @Test
    void testGenerateScenario_ValidInputs_ReturnsResponseEntity() {
        // Given
        ScenarioRequestDTO request = new ScenarioRequestDTO();
        request.setTechnology("Cloud Computing");
        request.setRole("System Administrator");
        request.setEnvironment("Production");

        // When
        ResponseEntity<ScenarioResponseDTO> response = scenarioService.generateScenario(request);

        // Then
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
    }

    @Test
    void testGenerateScenario_ReturnsOriginalInputs() {
        // Given
        ScenarioRequestDTO request = new ScenarioRequestDTO();
        request.setTechnology("Database Management");
        request.setRole("Database Administrator");
        request.setEnvironment("Enterprise Network");

        // When
        ScenarioResponseDTO response = scenarioService.generateScenario(request).getBody();

        // Then
        assertEquals("Database Management", response.getTechnology());
        assertEquals("Database Administrator", response.getRole());
        assertEquals("Enterprise Network", response.getEnvironment());
    }

    @Test
    void testGenerateScenario_ContainsValidScenario() {
        // Given
        ScenarioRequestDTO request = new ScenarioRequestDTO();
        request.setTechnology("Network Infrastructure");
        request.setRole("Network Engineer");
        request.setEnvironment("On-Premises Data Center");

        // When
        ScenarioResponseDTO response = scenarioService.generateScenario(request).getBody();

        // Then
        Scenario scenario = response.getScenario();
        assertNotNull(scenario);
        assertNotNull(scenario.getChallenge());
        assertNotNull(scenario.getIncident());
        assertNotNull(scenario.getTroubleShooting());
    }

    @Test
    void testGenerateScenario_ScenarioFromValidArrays() {
        // Given
        ScenarioRequestDTO request = new ScenarioRequestDTO();
        request.setTechnology("Cybersecurity");
        request.setRole("Security Analyst");
        request.setEnvironment("Cloud Infrastructure");

        // When
        ScenarioResponseDTO response = scenarioService.generateScenario(request).getBody();
        Scenario scenario = response.getScenario();

        // Then
        assertTrue(Arrays.asList(Data.CHALLENGES).contains(scenario.getChallenge()));
        assertTrue(Arrays.asList(Data.INCIDENTS).contains(scenario.getIncident()));
        assertTrue(Arrays.asList(Data.TROUBLESHOOTING_STEPS).contains(scenario.getTroubleShooting()));
    }

}