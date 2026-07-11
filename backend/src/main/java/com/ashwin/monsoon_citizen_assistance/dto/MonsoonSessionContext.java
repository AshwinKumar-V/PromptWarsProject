package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;

@Data
public class MonsoonSessionContext {
    private String resolvedCity;
    private double liveRainfallMmHr;
    private double liveWindSpeedKmph;
    private String inferredAlertLevel;
    private String targetLanguage;
}
