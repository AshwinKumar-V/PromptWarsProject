package com.ashwin.monsoon_citizen_assistance.controller;

import com.ashwin.monsoon_citizen_assistance.dto.*;
import com.ashwin.monsoon_citizen_assistance.service.MonsoonAiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/citizen")
@CrossOrigin(origins = "http://localhost:4200")
public class CitizenAssistanceController {

    private final MonsoonAiService monsoonAiService;

    public CitizenAssistanceController(MonsoonAiService monsoonAiService) {
        this.monsoonAiService = monsoonAiService;
    }

    @PostMapping("/session/init")
    public InitSessionResponse initSession(@RequestBody InitSessionRequest request) {
        return monsoonAiService.initializeSession(request);
    }

    @PostMapping("/session/checklist")
    public ModuleChecklistResponse fetchChecklist(@RequestBody ModuleChecklistRequest request) {
        return monsoonAiService.generateChecklist(request);
    }

    @PostMapping("/session/travel-advisory")
    public ModuleTravelResponse fetchTravelAdvisory(@RequestBody ModuleTravelRequest request) {
        return monsoonAiService.evaluateRoute(request);
    }
}
