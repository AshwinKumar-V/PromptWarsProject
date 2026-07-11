package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;

@Data
public class InitSessionResponse {
    private MonsoonSessionContext sessionContext;
    private String headlineDirective;
}
