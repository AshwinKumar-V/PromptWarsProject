package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;
import java.util.List;

@Data
public class ModuleTravelResponse {
    private String transitSafetyStatus;
    private List<String> knownFloodPointsToAvoid;
    private String safeAlternativeBypassRoute;
}
