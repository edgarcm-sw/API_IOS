package org.lasalle.model;

public class OperacionesResponse {
    private String titulo;
    private String operandos;
    private String suma;
    private String resta;
    private String multiplicacion;
    private String division;
    private String nota;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getOperandos() { return operandos; }
    public void setOperandos(String operandos) { this.operandos = operandos; }
    public String getSuma() { return suma; }
    public void setSuma(String suma) { this.suma = suma; }
    public String getResta() { return resta; }
    public void setResta(String resta) { this.resta = resta; }
    public String getMultiplicacion() { return multiplicacion; }
    public void setMultiplicacion(String multiplicacion) { this.multiplicacion = multiplicacion; }
    public String getDivision() { return division; }
    public void setDivision(String division) { this.division = division; }
    public String getNota() { return nota; }
    public void setNota(String nota) { this.nota = nota; }
}