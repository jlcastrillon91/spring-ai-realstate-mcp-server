package com.realestate.realestatecopilot.dto;

import java.util.List;

public class DescriptionResponse {
    private String descripcion;
    private List<String> bullets;
    private List<String> highlights;
    private List<String> warnings;

    // Getters and setters
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public List<String> getBullets() { return bullets; }
    public void setBullets(List<String> bullets) { this.bullets = bullets; }

    public List<String> getHighlights() { return highlights; }
    public void setHighlights(List<String> highlights) { this.highlights = highlights; }

    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }
}
