package com.ashwin.monsoon_citizen_assistance.dto;

import java.util.List;

public class ModuleTravelResponse {
    private String transitSafetyStatus;
    private List<String> knownFloodPointsToAvoid;
    private String safeAlternativeBypassRoute;

    public String getTransitSafetyStatus() { return transitSafetyStatus; }
    public void setTransitSafetyStatus(String s) { this.transitSafetyStatus = s; }
    public List<String> getKnownFloodPointsToAvoid() { return knownFloodPointsToAvoid; }
    public void setKnownFloodPointsToAvoid(List<String> p) { this.knownFloodPointsToAvoid = p; }
    public String getSafeAlternativeBypassRoute() { return safeAlternativeBypassRoute; }
    public void setSafeAlternativeBypassRoute(String r) { this.safeAlternativeBypassRoute = r; }
}
