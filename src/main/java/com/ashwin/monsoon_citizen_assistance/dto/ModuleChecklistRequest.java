package com.ashwin.monsoon_citizen_assistance.dto;

public class ModuleChecklistRequest {
    private MonsoonSessionContext sessionContext;
    private boolean hasInfants;
    private boolean hasPets;

    public MonsoonSessionContext getSessionContext() { return sessionContext; }
    public void setSessionContext(MonsoonSessionContext sc) { this.sessionContext = sc; }
    public boolean isHasInfants() { return hasInfants; }
    public void setHasInfants(boolean h) { this.hasInfants = h; }
    public boolean isHasPets() { return hasPets; }
    public void setHasPets(boolean h) { this.hasPets = h; }
}
