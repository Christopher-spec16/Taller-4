package com.example;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {

        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;

    }

    public void viajar(int distancia) {

        double consumo = distancia / 10.0;

        if (tieneRefrigeracion) {
            consumo = consumo * 2;
        }

        setCombustible(getCombustible() - consumo);

    }
}
