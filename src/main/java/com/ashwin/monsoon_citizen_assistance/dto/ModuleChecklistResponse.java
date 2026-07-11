package com.ashwin.monsoon_citizen_assistance.dto;

import java.util.List;

public class ModuleChecklistResponse {
    private List<String> mandatorySupplies;
    private List<String> physicalPropertyPrep;

    public List<String> getMandatorySupplies() { return mandatorySupplies; }
    public void setMandatorySupplies(List<String> ms) { this.mandatorySupplies = ms; }
    public List<String> getPhysicalPropertyPrep() { return physicalPropertyPrep; }
    public void setPhysicalPropertyPrep(List<String> pp) { this.physicalPropertyPrep = pp; }
}
