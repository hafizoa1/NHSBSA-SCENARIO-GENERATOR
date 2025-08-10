package com.nhsbsa.scenariogenerator.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhsbsa.scenariogenerator.model.Scenario;
import com.nhsbsa.scenariogenerator.model.ScenarioRequestDTO;
import com.nhsbsa.scenariogenerator.model.ScenarioResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

public class ControllerHelper {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    // WHEN methods - perform requests
    public MvcResult whenPostRequestIsMade(ScenarioRequestDTO request) {
        return performPost(toJsonString(request));
    }

    public MvcResult whenBadPostRequestIsMade(String invalidJson) {
        return performPost(invalidJson);
    }

    // THEN methods - assertions
    public void thenResponseIsOk(MvcResult response) {
        assertEquals(200, getStatusCode(response));
        assertEquals("application/json", getContentType(response));
    }

    public void thenResponseIsBadRequest(MvcResult response) {
        assertEquals(400, getStatusCode(response));
        assertEquals("application/json", getContentType(response));
    }

    public void thenResponseContainsValidScenario(MvcResult response, ScenarioRequestDTO originalRequest) {
        ScenarioResponseDTO responseBody = parseResponse(response, ScenarioResponseDTO.class);

        assertEquals(originalRequest.getTechnology(), responseBody.getTechnology());
        assertEquals(originalRequest.getRole(), responseBody.getRole());
        assertEquals(originalRequest.getEnvironment(), responseBody.getEnvironment());
        assertNotNull(responseBody.getScenario());
        assertNotNull(responseBody.getScenario().getChallenge());
        assertNotNull(responseBody.getScenario().getIncident());
        assertNotNull(responseBody.getScenario().getTroubleShooting());
    }

    public void thenErrorMessageIs(MvcResult response, String field, String expectedMessage) {
        Map<String, String> errorResponse = parseResponse(response, Map.class);
        assertEquals(expectedMessage, errorResponse.get(field));
    }

    // Helper methods
    private MvcResult performPost(String content) {
        try {
            return mockMvc.perform(post("/api/v1/scenarios/generate")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(content))
                    .andReturn();
        } catch (Exception e) {
            return null; // Or handle gracefully
        }
    }

    private String toJsonString(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return "{}";
        }
    }

    private <T> T parseResponse(MvcResult result, Class<T> clazz) {
        try {
            String json = result.getResponse().getContentAsString();
            return objectMapper.readValue(json, clazz);
        } catch (Exception e) {
            return null;
        }
    }

    private int getStatusCode(MvcResult result) {
        return result.getResponse().getStatus();
    }

    private String getContentType(MvcResult result) {
        return result.getResponse().getContentType();
    }
}
