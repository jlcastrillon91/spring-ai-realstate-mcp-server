package com.realestate.realestatecopilot.dto;

import java.util.List;

public class PropertyData {
    private String tipo; // piso/casa/ático/estudio/duplex
    private String operacion; // venta/alquiler
    private String direccion; // barrio/zona/ciudad + puntos de interés
    private Double m2Construidos;
    private Double m2Utiles;
    private Integer habitaciones;
    private Integer banos;
    private String planta;
    private Boolean ascensor;
    private String orientacion;
    private String exteriorInterior; // exterior/interior
    private String estado; // reformado/a reformar/obra nueva
    private Integer anoConstruccion;
    private List<String> extras; // terraza, balcón, etc.
    private String certificadoEnergetico;
    private Double precio;
    private Double gastos; // comunidad/IBI
    private String disponibilidad; // para alquiler
    private Double fianza;
    private String duracionMinima;
    private Boolean mascotas;
    private String zonaTransporte;
    private String zonaServicios;
    private String zonaColegios;
    private String zonaOcio;
    private String zonaSeguridad;
    private String vidaBarrio;

    // Getters and setters
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getOperacion() { return operacion; }
    public void setOperacion(String operacion) { this.operacion = operacion; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Double getM2Construidos() { return m2Construidos; }
    public void setM2Construidos(Double m2Construidos) { this.m2Construidos = m2Construidos; }

    public Double getM2Utiles() { return m2Utiles; }
    public void setM2Utiles(Double m2Utiles) { this.m2Utiles = m2Utiles; }

    public Integer getHabitaciones() { return habitaciones; }
    public void setHabitaciones(Integer habitaciones) { this.habitaciones = habitaciones; }

    public Integer getBanos() { return banos; }
    public void setBanos(Integer banos) { this.banos = banos; }

    public String getPlanta() { return planta; }
    public void setPlanta(String planta) { this.planta = planta; }

    public Boolean getAscensor() { return ascensor; }
    public void setAscensor(Boolean ascensor) { this.ascensor = ascensor; }

    public String getOrientacion() { return orientacion; }
    public void setOrientacion(String orientacion) { this.orientacion = orientacion; }

    public String getExteriorInterior() { return exteriorInterior; }
    public void setExteriorInterior(String exteriorInterior) { this.exteriorInterior = exteriorInterior; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Integer getAnoConstruccion() { return anoConstruccion; }
    public void setAnoConstruccion(Integer anoConstruccion) { this.anoConstruccion = anoConstruccion; }

    public List<String> getExtras() { return extras; }
    public void setExtras(List<String> extras) { this.extras = extras; }

    public String getCertificadoEnergetico() { return certificadoEnergetico; }
    public void setCertificadoEnergetico(String certificadoEnergetico) { this.certificadoEnergetico = certificadoEnergetico; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Double getGastos() { return gastos; }
    public void setGastos(Double gastos) { this.gastos = gastos; }

    public String getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(String disponibilidad) { this.disponibilidad = disponibilidad; }

    public Double getFianza() { return fianza; }
    public void setFianza(Double fianza) { this.fianza = fianza; }

    public String getDuracionMinima() { return duracionMinima; }
    public void setDuracionMinima(String duracionMinima) { this.duracionMinima = duracionMinima; }

    public Boolean getMascotas() { return mascotas; }
    public void setMascotas(Boolean mascotas) { this.mascotas = mascotas; }

    public String getZonaTransporte() { return zonaTransporte; }
    public void setZonaTransporte(String zonaTransporte) { this.zonaTransporte = zonaTransporte; }

    public String getZonaServicios() { return zonaServicios; }
    public void setZonaServicios(String zonaServicios) { this.zonaServicios = zonaServicios; }

    public String getZonaColegios() { return zonaColegios; }
    public void setZonaColegios(String zonaColegios) { this.zonaColegios = zonaColegios; }

    public String getZonaOcio() { return zonaOcio; }
    public void setZonaOcio(String zonaOcio) { this.zonaOcio = zonaOcio; }

    public String getZonaSeguridad() { return zonaSeguridad; }
    public void setZonaSeguridad(String zonaSeguridad) { this.zonaSeguridad = zonaSeguridad; }

    public String getVidaBarrio() { return vidaBarrio; }
    public void setVidaBarrio(String vidaBarrio) { this.vidaBarrio = vidaBarrio; }
}
