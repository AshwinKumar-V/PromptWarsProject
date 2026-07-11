package com.ashwin.monsoon_citizen_assistance.dto;

public class ModuleTravelRequest {
    private MonsoonSessionContext sessionContext;
    private String routeOrigin;
    private String routeDestination;

    public MonsoonSessionContext getSessionContext() { return sessionContext; }
    public void setSessionContext(MonsoonSessionContext sc) { this.sessionContext = sc; }
    public String getRouteOrigin() { return routeOrigin; }
    public void setRouteOrigin(String o) { this.routeOrigin = o; }
    public String getRouteDestination() { return routeDestination; }
    public void setRouteDestination(String d) { this.routeDestination = d; }
}
