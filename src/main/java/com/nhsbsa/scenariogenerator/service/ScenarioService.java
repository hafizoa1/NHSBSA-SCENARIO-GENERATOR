package com.nhsbsa.scenariogenerator.service;

import com.nhsbsa.scenariogenerator.model.Scenario;
import com.nhsbsa.scenariogenerator.model.ScenarioRequestDTO;
import com.nhsbsa.scenariogenerator.model.ScenarioResponseDTO;
import com.nhsbsa.scenariogenerator.utils.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ScenarioService {

    private final Random randomSelector = new Random();

    public ResponseEntity<ScenarioResponseDTO> generateScenario(ScenarioRequestDTO scenarioRequestDTO) {

        ScenarioResponseDTO generatedScenario = new ScenarioResponseDTO(scenarioRequestDTO);

        generatedScenario.setScenario(generateRandomScenario());

        return ResponseEntity.ok(generatedScenario);

    }

    private Scenario generateRandomScenario() {

        return Scenario.builder()
                .challenge(Data.CHALLENGES[randomSelector.nextInt(Data.CHALLENGES.length)])
                .incident(Data.INCIDENTS[randomSelector.nextInt(Data.INCIDENTS.length)])
                .troubleShooting(Data.TROUBLESHOOTING_STEPS[randomSelector.nextInt(Data.TROUBLESHOOTING_STEPS.length)])
                .build();

    }

}
