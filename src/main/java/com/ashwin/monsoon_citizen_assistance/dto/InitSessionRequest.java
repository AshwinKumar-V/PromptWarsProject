package com.ashwin.monsoon_citizen_assistance.dto;

public class InitSessionRequest {
    private String location;
    private String preferredLanguage;

    public String getLocation() { return location; }
    public void setLocation(String l) { this.location = l; }
    public String getPreferredLanguage() { return preferredLanguage; }
    public void setPreferredLanguage(String lang) { this.preferredLanguage = lang; }
}
