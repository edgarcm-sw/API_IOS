package org.lasalle.model;

public class CirculoResponse {
    private String figura;
    private String radioIngresado;
    private String formulaAplicada;
    private String areaCalculada;
    private String observaciones;

    public CirculoResponse() {}

    public CirculoResponse(String figura, double radio, String formula, double area, String unidad) {
        this.figura = figura;
        this.radioIngresado = radio + " unidades";
        this.formulaAplicada = formula;
        this.areaCalculada = area + " " + unidad;
    }

    public String getFigura() { return figura; }
    public void setFigura(String figura) { this.figura = figura; }
    public String getRadioIngresado() { return radioIngresado; }
    public void setRadioIngresado(String radioIngresado) { this.radioIngresado = radioIngresado; }
    public String getFormulaAplicada() { return formulaAplicada; }
    public void setFormulaAplicada(String formulaAplicada) { this.formulaAplicada = formulaAplicada; }
    public String getAreaCalculada() { return areaCalculada; }
    public void setAreaCalculada(String areaCalculada) { this.areaCalculada = areaCalculada; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}