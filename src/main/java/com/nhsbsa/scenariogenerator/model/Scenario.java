package com.nhsbsa.scenariogenerator.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Scenario {

    private String challenge;

    private String incident;

    private String troubleShooting;
}
