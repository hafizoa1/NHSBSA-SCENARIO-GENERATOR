package com.nhsbsa.scenariogenerator.controller;

import com.nhsbsa.scenariogenerator.model.ScenarioRequestDTO;
import com.nhsbsa.scenariogenerator.model.ScenarioResponseDTO;
import com.nhsbsa.scenariogenerator.service.ScenarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/scenarios")
@Tag(name = "Scenario Generator", description = "API for generating random IT scenarios")
@Validated
@AllArgsConstructor
public class ScenarioController {


    private final ScenarioService scenarioService;


    @PostMapping("/generate")
    @Operation(summary = "Generate IT Scenario",
            description = "Generates a random IT scenario based on provided technology, role, and environment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Scenario generated successfully"),
            @ApiResponse(responseCode = "400", description = "invalid input parameters")
    })
    public ResponseEntity<ScenarioResponseDTO> generateScenario(
           @Valid @RequestBody ScenarioRequestDTO scenarioRequestDTO) {
        return scenarioService.generateScenario(scenarioRequestDTO);
    }
}