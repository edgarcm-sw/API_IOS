package org.lasalle.model;

public class PeceraPanoramicaResponse {
    private String descripcion;
    private String dimensiones;
    private String volumenBruto;
    private String capacidadNeta;
    private String formula;
    private String notaTecnica;

    public PeceraPanoramicaResponse() {}

    public PeceraPanoramicaResponse(double largo, double ancho, double alto, double vol, double litros) {
        this.descripcion = "Cálculo de Volumen y Capacidad de Acuario";
        this.dimensiones = String.format("L: %.2f cm, An: %.2f cm, Al: %.2f cm", largo, ancho, alto);
        this.volumenBruto = vol + " cm³";
        this.capacidadNeta = litros + " Litros";
        this.formula = "V = (Largo × Ancho × Alto) / 1000";
    }

    // Getters y Setters
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getDimensiones() { return dimensiones; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }
    public String getVolumenBruto() { return volumenBruto; }
    public void setVolumenBruto(String volumenBruto) { this.volumenBruto = volumenBruto; }
    public String getCapacidadNeta() { return capacidadNeta; }
    public void setCapacidadNeta(String capacidadNeta) { this.capacidadNeta = capacidadNeta; }
    public String getFormula() { return formula; }
    public void setFormula(String formula) { this.formula = formula; }
    public String getNotaTecnica() { return notaTecnica; }
    public void setNotaTecnica(String notaTecnica) { this.notaTecnica = notaTecnica; }
}