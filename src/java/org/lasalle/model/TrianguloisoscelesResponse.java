package org.lasalle.model;

public class TrianguloisoscelesResponse {
    private String figura;
    private String datosEntrada;
    private String alturaProcedimiento;
    private String formulaArea;
    private String resultadoFinal;

    public TrianguloisoscelesResponse() {}

    public TrianguloisoscelesResponse(String figura, double base, double lado, double altura, 
                                     String formula, double area, String unidad) {
        this.figura = figura;
        this.datosEntrada = String.format("Base: %.2f, Lados iguales: %.2f", base, lado);
        this.alturaProcedimiento = "Altura calculada: " + altura;
        this.formulaArea = formula;
        this.resultadoFinal = area + " " + unidad;
    }

    // Getters y Setters
    public String getFigura() { return figura; }
    public void setFigura(String figura) { this.figura = figura; }
    public String getDatosEntrada() { return datosEntrada; }
    public void setDatosEntrada(String datosEntrada) { this.datosEntrada = datosEntrada; }
    public String getAlturaProcedimiento() { return alturaProcedimiento; }
    public void setAlturaProcedimiento(String alturaProcedimiento) { this.alturaProcedimiento = alturaProcedimiento; }
    public String getFormulaArea() { return formulaArea; }
    public void setFormulaArea(String formulaArea) { this.formulaArea = formulaArea; }
    public String getResultadoFinal() { return resultadoFinal; }
    public void setResultadoFinal(String resultadoFinal) { this.resultadoFinal = resultadoFinal; }
}