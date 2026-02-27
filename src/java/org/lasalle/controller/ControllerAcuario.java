package org.lasalle.controller;

import org.lasalle.model.PeceraPanoramicaResponse;

public class ControllerAcuario {

    public PeceraPanoramicaResponse calcularPecera(double largo, double ancho, double alto) {
        double volumenCm3 = redondear(largo * ancho * alto);
        double capacidadLitros = redondear(volumenCm3 / 1000.0);

        return new PeceraPanoramicaResponse(
                largo, 
                ancho, 
                alto, 
                volumenCm3, 
                capacidadLitros
        );
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}