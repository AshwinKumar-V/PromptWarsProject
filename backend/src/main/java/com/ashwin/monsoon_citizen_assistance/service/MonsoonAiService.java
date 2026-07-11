package com.ashwin.monsoon_citizen_assistance.service;

import com.ashwin.monsoon_citizen_assistance.dto.*;

public interface MonsoonAiService {
    InitSessionResponse initializeSession(InitSessionRequest request);
    ModuleChecklistResponse generateChecklist(ModuleChecklistRequest request);
    ModuleTravelResponse evaluateRoute(ModuleTravelRequest request);
}
