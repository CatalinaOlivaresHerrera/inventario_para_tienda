package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String marca;
    private int memoriaRAM;
    private String numeroSerie;

    public ComputadoraPortatil(String nombre, float precio, int cantidadDisponible, String marca, int memoriaRAM,
            String numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }
    public ComputadoraPortatil(String nombre, float precio, String marca, int memoriaRAM, String numeroSerie) {
        super(nombre, precio);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getMemoriaRAM() {
        return memoriaRAM;
    }
    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }
    public String getNumeroSerie() {
        return numeroSerie;
    }
    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
 
    @Override
    public void mostrarInformacion(){
        System.out.println("=== Computadora ===");
        super.mostrarInformacion();
        System.out.println("Marca de tu pc es: " + marca );
        System.out.println("Tu memoria ram es de : " + memoriaRAM + "GB");
        System.out.println("El numero de serie es: " + numeroSerie);
        System.out.println("-------------------");
    }
    
}
