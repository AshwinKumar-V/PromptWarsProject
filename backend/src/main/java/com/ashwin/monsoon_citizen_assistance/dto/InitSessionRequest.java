package com.ashwin.monsoon_citizen_assistance.dto;

import lombok.Data;

@Data
public class InitSessionRequest {
    private String location;
    private String preferredLanguage;
}
