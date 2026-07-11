package com.ashwin.monsoon_citizen_assistance.dto;

public class MonsoonSessionContext {
    private String resolvedCity;
    private double liveRainfallMmHr;
    private double liveWindSpeedKmph;
    private String inferredAlertLevel;
    private String targetLanguage;

    // Getters and Setters
    public String getResolvedCity() { return resolvedCity; }
    public void setResolvedCity(String c) { this.resolvedCity = c; }
    public double getLiveRainfallMmHr() { return liveRainfallMmHr; }
    public void setLiveRainfallMmHr(double r) { this.liveRainfallMmHr = r; }
    public double getLiveWindSpeedKmph() { return liveWindSpeedKmph; }
    public void setLiveWindSpeedKmph(double w) { this.liveWindSpeedKmph = w; }
    public String getInferredAlertLevel() { return inferredAlertLevel; }
    public void setInferredAlertLevel(String a) { this.inferredAlertLevel = a; }
    public String getTargetLanguage() { return targetLanguage; }
    public void setTargetLanguage(String l) { this.targetLanguage = l; }
}
