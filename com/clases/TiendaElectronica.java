package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }

    public void mostrarInformacionDeTienda() {
        System.out.println("\n=== INFORMACIÓN DE TODA LA TIENDA ===");
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay cuentas bancarias registradas.");
        } else {
            for (int i = 0; i < listaDeProductos.size(); i++) {
                ProductoElectrodomestico producto = listaDeProductos.get(i);
                System.out.println("Producto #" + (i + 1) + ":");
                producto.mostrarInformacion();
                System.out.println();
            }
        }
        System.out.println("Total de cuentas: " + listaDeProductos.size());
    }

    public ProductoElectrodomestico buscaProductoElectrodomestico(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null; 
    }


    public void realizarVenta(String nombreProducto, int cantidad) {
        ProductoElectrodomestico producto = buscaProductoElectrodomestico(nombreProducto);
        
        if (producto == null) {
            System.out.println("Producto no encontrado: " + nombreProducto);
            return;
        }

        if (producto.getCantidadDisponible() <= 0) {
            System.out.println("Producto agotado: " + nombreProducto);
            return;
        }

        if (producto.getCantidadDisponible() >= cantidad) {
            producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidad);
            System.out.println("Venta realizada: " + cantidad + " unidades de " + nombreProducto);
            System.out.println("Nueva cantidad disponible: " + producto.getCantidadDisponible());
        } else {
            System.out.println("Stock insuficiente. Disponible: " + producto.getCantidadDisponible());
        }
    }

    // Getter para la lista de productos
    public ArrayList<ProductoElectrodomestico> getListaDeProductos() {
        return listaDeProductos;
    }
}