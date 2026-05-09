package com.realestate.realestatecopilot.dto;

import java.util.List;

public class Preferences {
    private String tono; // premium / familiar / inversor / juvenil / neutral
    private String longitud; // corta / media / larga
    private String idioma; // ES / EN
    private List<String> noDecir; // lista de claims prohibidos

    // Getters and setters
    public String getTono() { return tono; }
    public void setTono(String tono) { this.tono = tono; }

    public String getLongitud() { return longitud; }
    public void setLongitud(String longitud) { this.longitud = longitud; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public List<String> getNoDecir() { return noDecir; }
    public void setNoDecir(List<String> noDecir) { this.noDecir = noDecir; }
}
