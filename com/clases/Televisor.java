package com.clases;

public class Televisor extends ProductoElectrodomestico {
    private double tamanoPantalla;
    private String resolucion;

    public Televisor(String nombre, float precio, int cantidadDisponible, 
                    double tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    public double getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(double tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== TELEVISOR ===");
        super.mostrarInformacion();
        System.out.println("Tamano de Pantalla: " + tamanoPantalla + " pulgadas");
        System.out.println("Resolucion: " + resolucion);
        System.out.println("-------------------");
    }
}