package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto("CAM001", 80, 500, true);
        BuqueCarga buque = new BuqueCarga("BUQ001", 90, 10000, 50);

        camion.setCombustible(-20);

        System.out.println("Combustible actual del camión: " + camion.getCombustible());

        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {

            t.viajar(100);

            System.out.println("Combustible restante: " + t.getCombustible());

        }

        buque.atracarEnPuerto();
        buque.mostrarDatos();

    }

    }