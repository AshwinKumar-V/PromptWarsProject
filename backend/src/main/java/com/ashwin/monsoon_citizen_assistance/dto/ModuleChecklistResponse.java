package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;
import java.util.List;

@Data
public class ModuleChecklistResponse {
    private List<String> mandatorySupplies;
    private List<String> physicalPropertyPrep;
}
