package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;

@Data
public class ModuleChecklistRequest {
    private MonsoonSessionContext sessionContext;
    private boolean hasInfants;
    private boolean hasPets;
}
