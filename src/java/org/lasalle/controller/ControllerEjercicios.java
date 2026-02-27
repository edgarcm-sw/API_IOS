package org.lasalle.controller;

import org.lasalle.model.CirculoResponse;
import org.lasalle.model.TrianguloisoscelesResponse;

public class ControllerEjercicios {

    public CirculoResponse getAreaCirculo(double radio) {
        double area = Math.PI * Math.pow(radio, 2);

        return new CirculoResponse(
                "Círculo Geométrico",
                radio,
                "Área = π × r²",
                redondear(area),
                "unidades²"
        );
    }

    public TrianguloisoscelesResponse getAreaTrianguloIsosceles(double base, double lado) {
        double altura = Math.sqrt(Math.pow(lado, 2) - Math.pow(base / 2.0, 2));
        double area = (base * altura) / 2.0;

        return new TrianguloisoscelesResponse(
                "Triángulo Isósceles",
                base,
                lado,
                redondear(altura),
                "A = (base × h) / 2",
                redondear(area),
                "unidades²"
        );
    }

    private double redondear(double valor) {
        return Math.round(valor * 10000.0) / 10000.0;
    }
}