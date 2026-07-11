package com.ashwin.monsoon_citizen_assistance.dto;

public class InitSessionResponse {
    private MonsoonSessionContext sessionContext;
    private String headlineDirective;

    public MonsoonSessionContext getSessionContext() { return sessionContext; }
    public void setSessionContext(MonsoonSessionContext sc) { this.sessionContext = sc; }
    public String getHeadlineDirective() { return headlineDirective; }
    public void setHeadlineDirective(String hd) { this.headlineDirective = hd; }
}
