package com.ashwin.monsoon_citizen_assistance.service;

import com.ashwin.monsoon_citizen_assistance.dto.*;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class MonsoonAiServiceImpl implements MonsoonAiService {

    private final AiService aiService;

    public MonsoonAiServiceImpl(AiService aiService) {
        this.aiService = aiService;
    }

    @Override
    public InitSessionResponse initializeSession(InitSessionRequest request) {
        BeanOutputConverter<InitSessionResponse> converter = new BeanOutputConverter<>(InitSessionResponse.class);

        // MOCK INTERMEDIARY STEP: Simulates real-time API parameter resolution logic
        double dummyRainfall = 65.0; // Simulated severe cloudburst precipitation
        double dummyWind = 55.0;     // Simulated gale winds
        String inferredAlert = "WARNING";

        String promptString = """
                You are a national emergency crisis initialization engine. 
                Process this citizen location check:
                - Target Location: {location}
                - Live Rainfall Volume: {rain} mm/hr
                - Live Wind Velocity: {wind} km/h
                - Assigned Severe Level Tier: {alert}
                
                Build a unified 'sessionContext' mapping back those incoming metrics perfectly.
                Provide a short, punchy 'headlineDirective' warning instruction tailored to {location}.
                Translate all content strings exclusively into this language: {lang}.
                
                {format}
                """;

        PromptTemplate template = new PromptTemplate(promptString);
        Prompt prompt = template.create(Map.of(
                "location", request.getLocation(),
                "rain", dummyRainfall,
                "wind", dummyWind,
                "alert", inferredAlert,
                "lang", request.getPreferredLanguage() == null ? "English" : request.getPreferredLanguage(),
                "format", converter.getFormat()
        ));

        return converter.convert(aiService.callModelStructured(prompt));
    }

    @Override
    public ModuleChecklistResponse generateChecklist(ModuleChecklistRequest request) {
        BeanOutputConverter<ModuleChecklistResponse> converter = new BeanOutputConverter<>(ModuleChecklistResponse.class);
        MonsoonSessionContext context = request.getSessionContext();

        String promptString = """
                You are an emergency inventory specialist. Build a targeted disaster checklist for a family.
                Context parameters:
                - Active City Context: {city}
                - Active Severe Alert Tier: {alert}
                - Target Family Profile Needs: [Has Infants: {infants}, Has Pets: {pets}]
                
                Requirements:
                1. Scale food, medical supply recommendations inside 'mandatorySupplies' reflecting the infants/pets profile state.
                2. Formulate immediate physical property securing steps inside 'physicalPropertyPrep'.
                3. Respond entirely using this language translation requirement: {lang}.
                
                {format}
                """;

        PromptTemplate template = new PromptTemplate(promptString);
        Prompt prompt = template.create(Map.of(
                "city", context.getResolvedCity(),
                "alert", context.getInferredAlertLevel(),
                "infants", request.isHasInfants(),
                "pets", request.isHasPets(),
                "lang", context.getTargetLanguage(),
                "format", converter.getFormat()
        ));

        return converter.convert(aiService.callModelStructured(prompt));
    }

    @Override
    public ModuleTravelResponse evaluateRoute(ModuleTravelRequest request) {
        BeanOutputConverter<ModuleTravelResponse> converter = new BeanOutputConverter<>(ModuleTravelResponse.class);
        MonsoonSessionContext context = request.getSessionContext();

        String promptString = """
                You are an expert real-time urban traffic disaster navigator. Evaluate a travel route path.
                Context variables:
                - Targeted City: {city}
                - Weather Context: [Rain: {rain}mm/hr, Wind: {wind}km/h]
                - Planned Commute: From '{origin}' to '{destination}'
                
                Identify low-lying routes or subways prone to severe waterlogging within {city} along that path.
                Compute a 'transitSafetyStatus' indicator and map out an alternative safe bypass path.
                Translate the response text fields completely into this language: {lang}.
                
                {format}
                """;

        PromptTemplate template = new PromptTemplate(promptString);
        Prompt prompt = template.create(Map.of(
                "city", context.getResolvedCity(),
                "rain", context.getLiveRainfallMmHr(),
                "wind", context.getLiveWindSpeedKmph(),
                "origin", request.getRouteOrigin(),
                "destination", request.getRouteDestination(),
                "lang", context.getTargetLanguage(),
                "format", converter.getFormat()
        ));

        return converter.convert(aiService.callModelStructured(prompt));
    }
}
