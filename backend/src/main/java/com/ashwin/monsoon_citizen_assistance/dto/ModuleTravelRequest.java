package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;

@Data
public class ModuleTravelRequest {
    private MonsoonSessionContext sessionContext;
    private String routeOrigin;
    private String routeDestination;
}
