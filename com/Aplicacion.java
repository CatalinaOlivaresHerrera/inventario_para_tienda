package com;

import com.clases.ComputadoraPortatil;
import com.clases.ProductoElectrodomestico;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        //Crear la tienda
        TiendaElectronica tienda = new TiendaElectronica();

        //Se debe instanciar los objetos de cada clase
        Televisor tv1 = new Televisor("Samsung QLED 55", 899.99f, 10, 55.0, "4K");
        Televisor tv2 = new Televisor("LG OLED 65", 1299.99f, 5, 65.0, "8K");

        ComputadoraPortatil laptop1 = new ComputadoraPortatil("Dell XPS 13", 111.22f, "dell", 15, "hsadsdas");
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("Dell XPS 14", 111.55f, "dell", 32, "qweq");

        // Agregar productos

        System.out.println("=====Agregado producto al inventario====");
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);

        //Mostrar todos los producto

        
        System.out.println("\n=== REALIZANDO VENTAS ===");
        tienda.realizarVenta("Sangung QLED 55", 2);
        tienda.realizarVenta("MacBook Pro", 1);
        tienda.realizarVenta("LG OLED 65", 3);

        // Intentar vender más de lo disponible
        tienda.realizarVenta("MacBook Pro", 5);

        // Mostrar inventario después de las ventas
        System.out.println("\n=== INVENTARIO DESPUÉS DE VENTAS ===");
        tienda.mostrarInformacionDeTienda();

        // Probar búsqueda de productos
        System.out.println("\n=== PRUEBA DE BÚSQUEDA ===");
        ProductoElectrodomestico productoBuscado = tienda.buscaProductoElectrodomestico("Dell XPS 13");
        if (productoBuscado != null) {
            System.out.println("Producto encontrado:");
            productoBuscado.mostrarInformacion();
        } else {
            System.out.println("Producto no encontrado.");
        }

        // Probar venta de producto agotado
        System.out.println("\n=== PRUEBA DE PRODUCTO AGOTADO ===");
        // Agotar un producto
        tienda.realizarVenta("MacBook Pro", 2); // Debería agotarlo
        tienda.realizarVenta("MacBook Pro", 1); // Debería mostrar "Producto agotado"
    }
        
    
}
