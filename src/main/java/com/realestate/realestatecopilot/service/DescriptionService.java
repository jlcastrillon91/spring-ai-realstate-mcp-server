package com.realestate.realestatecopilot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.realestate.realestatecopilot.dto.DescriptionResponse;
import com.realestate.realestatecopilot.dto.Preferences;
import com.realestate.realestatecopilot.dto.PropertyData;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DescriptionService {

    private final OpenAiChatModel openAiChatModel;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public DescriptionService(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }

    @Tool(description = "Generates a real estate ad description for Idealista based on property data, user preferences, and photo descriptions. Returns a JSON response with the main description, feature bullets, highlights, and any compliance warnings.")
    public DescriptionResponse generatePropertyDescription(
            PropertyData propertyData,
            Preferences preferences,
            List<String> photoDescriptions) {
        
        // Validate required fields
        if (propertyData.getTipo() == null || propertyData.getM2Construidos() == null ||
            propertyData.getHabitaciones() == null || propertyData.getPrecio() == null) {
            DescriptionResponse errorResponse = new DescriptionResponse();
            errorResponse.setWarnings(List.of(
                "Missing required fields: type, m², rooms, or price. Please provide all mandatory information."
            ));
            return errorResponse;
        }

        String photoAnalysis = String.join("\n", photoDescriptions != null ? photoDescriptions : new ArrayList<>());
        String promptText = buildPrompt(propertyData, preferences, photoAnalysis);

        try {
            Prompt prompt = new Prompt(promptText);
            ChatResponse response = openAiChatModel.call(prompt);
            String content = response.getResult().getOutput().getText();
            
            JsonNode jsonNode = objectMapper.readTree(content);
            DescriptionResponse res = new DescriptionResponse();
            res.setDescripcion(jsonNode.get("descripcion").asText());
            res.setBullets(objectMapper.convertValue(jsonNode.get("bullets"), List.class));
            res.setHighlights(objectMapper.convertValue(jsonNode.get("highlights"), List.class));
            res.setWarnings(objectMapper.convertValue(jsonNode.get("warnings"), List.class));
            return res;
        } catch (Exception e) {
            // Fallback response if JSON parsing fails
            DescriptionResponse res = new DescriptionResponse();
            res.setDescripcion("Error generating description: " + e.getMessage());
            res.setBullets(new ArrayList<>());
            res.setHighlights(new ArrayList<>());
            res.setWarnings(List.of("Failed to parse AI response: " + e.getMessage()));
            return res;
        }
    }

    private String buildPrompt(PropertyData propertyData, Preferences preferences, String photoAnalysis) {
        StringBuilder sb = new StringBuilder();
        sb.append("Eres un redactor inmobiliario experto. Genera una descripción para Idealista basada en los datos proporcionados.\n\n");
        sb.append("Datos del inmueble:\n");
        sb.append("- Tipo: ").append(propertyData.getTipo()).append("\n");
        sb.append("- Operación: ").append(propertyData.getOperacion()).append("\n");
        sb.append("- Dirección: ").append(propertyData.getDireccion()).append("\n");
        sb.append("- m² construidos: ").append(propertyData.getM2Construidos()).append("\n");
        sb.append("- m² útiles: ").append(propertyData.getM2Utiles()).append("\n");
        sb.append("- Habitaciones: ").append(propertyData.getHabitaciones()).append("\n");
        sb.append("- Baños: ").append(propertyData.getBanos()).append("\n");
        sb.append("- Planta: ").append(propertyData.getPlanta()).append("\n");
        sb.append("- Ascensor: ").append(propertyData.getAscensor() != null ? propertyData.getAscensor() : "No especificado").append("\n");
        sb.append("- Orientación: ").append(propertyData.getOrientacion()).append("\n");
        sb.append("- Exterior/Interior: ").append(propertyData.getExteriorInterior()).append("\n");
        sb.append("- Estado: ").append(propertyData.getEstado()).append("\n");
        sb.append("- Año construcción: ").append(propertyData.getAnoConstruccion()).append("\n");
        sb.append("- Extras: ").append(propertyData.getExtras() != null ? String.join(", ", propertyData.getExtras()) : "").append("\n");
        sb.append("- Certificado energético: ").append(propertyData.getCertificadoEnergetico()).append("\n");
        sb.append("- Precio: ").append(propertyData.getPrecio()).append("\n");
        sb.append("- Gastos: ").append(propertyData.getGastos()).append("\n");
        sb.append("- Disponibilidad: ").append(propertyData.getDisponibilidad()).append("\n");
        sb.append("- Fianza: ").append(propertyData.getFianza()).append("\n");
        sb.append("- Duración mínima: ").append(propertyData.getDuracionMinima()).append("\n");
        sb.append("- Mascotas: ").append(propertyData.getMascotas() != null ? propertyData.getMascotas() : "No especificado").append("\n");
        sb.append("Características de la zona:\n");
        sb.append("- Transporte: ").append(propertyData.getZonaTransporte()).append("\n");
        sb.append("- Servicios: ").append(propertyData.getZonaServicios()).append("\n");
        sb.append("- Colegios: ").append(propertyData.getZonaColegios()).append("\n");
        sb.append("- Ocio: ").append(propertyData.getZonaOcio()).append("\n");
        sb.append("- Seguridad: ").append(propertyData.getZonaSeguridad()).append("\n");
        sb.append("- Vida de barrio: ").append(propertyData.getVidaBarrio()).append("\n");
        sb.append("Análisis de fotos: ").append(photoAnalysis).append("\n\n");
        sb.append("Preferencias de copy:\n");
        sb.append("- Tono: ").append(preferences.getTono() != null ? preferences.getTono() : "neutral").append("\n");
        sb.append("- Longitud: ").append(preferences.getLongitud() != null ? preferences.getLongitud() : "media").append("\n");
        sb.append("- Idioma: ").append(preferences.getIdioma() != null ? preferences.getIdioma() : "ES").append("\n");
        sb.append("- No decir: ").append(preferences.getNoDecir() != null ? String.join(", ", preferences.getNoDecir()) : "").append("\n\n");
        sb.append("Genera la descripción en el idioma especificado, con el tono y longitud indicados.\n");
        sb.append("Estructura: gancho (1-2 frases) → descripción por bloques (inmueble → distribución → extras → zona → llamada a la acción).\n");
        sb.append("Devuelve la respuesta en formato JSON válido con campos:\n");
        sb.append("- descripcion (string): texto principal\n");
        sb.append("- bullets (array de strings): 5-8 características clave\n");
        sb.append("- highlights (array de strings): 3-5 puntos diferenciadores\n");
        sb.append("- warnings (array de strings): cualquier alerta de validación o datos faltantes\n");
        sb.append("Restricciones:\n");
        sb.append("- No inventar características no verificadas\n");
        sb.append("- Mantener consistencia con los datos (m², hab., etc.)\n");
        sb.append("- No incluir datos sensibles (dirección exacta si se prefiere privacidad)\n");
        sb.append("- No usar lenguaje discriminatorio\n");
        sb.append("- Respetar los términos prohibidos en 'No decir'");
        return sb.toString();
    }
}
