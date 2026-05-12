package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ProductoTest {

    @Test
    void testNuevo() {
        Producto producto = new Producto("pan", 0.50f, 1);

        assertEquals("pan", producto.getNombre());
        assertEquals(0.50f, producto.getPrecio());
        assertEquals(1, producto.getCantidad());
    }

    @Test
    void testPrecioTotal() {
        Producto producto = new Producto("pan", 0.50f, 4);

        assertEquals(2f, producto.precioTotal());
    }
}