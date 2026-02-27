package org.lasalle.controller;

import org.lasalle.model.OperacionesResponse;

public class ControllerCalculadora {

    public OperacionesResponse getOperaciones(double a, double b) {
        OperacionesResponse res = new OperacionesResponse();
        
        res.setOperandos(String.format("Valores ingresados: %.2f, %.2f", a, b));
        res.setSuma(String.format("%.2f + %.2f = %.2f", a, b, redondear(a + b)));
        res.setResta(String.format("%.2f - %.2f = %.2f", a, b, redondear(a - b)));
        res.setMultiplicacion(String.format("%.2f * %.2f = %.2f", a, b, redondear(a * b)));

        if (b == 0) {
            res.setDivision("Indefinida: No es posible dividir entre cero");
        } else {
            res.setDivision(String.format("%.2f / %.2f = %.4f", a, b, redondear(a / b)));
        }
        
        return res;
    }

    private double redondear(double valor) {
        return Math.round(valor * 10000.0) / 10000.0;
    }
}