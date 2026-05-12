package org.cuatrovientos.ed;

import java.util.ArrayList;

public class Factura {
    private ArrayList<Producto> productos;

    public Factura() {
        productos = new ArrayList<>();
    }

    public void addProducto(Producto producto) {
        productos.add(producto);
    }

    public float totalFactura() {
        float total = 0;

        for (Producto producto : productos) {
            total += producto.precioTotal();
        }
        
        return total;
    }

    public float aplicarIva(float iva) {
        return totalFactura() + (totalFactura() * iva / 100);
    }
}