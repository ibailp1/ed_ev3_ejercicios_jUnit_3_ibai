package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class FacturaTest {

    @Test
    void testTotalFactura() {

        Factura factura = new Factura();

        factura.addProducto(new Producto("pan", 1.0f, 2));
        factura.addProducto(new Producto("leche", 2.0f, 1));

        assertEquals(4.0f, factura.totalFactura());
    }

    @Test
    void testAplicarIva() {

        Factura factura = new Factura();

        factura.addProducto(new Producto("pan", 1.0f, 2));

        assertEquals(2.42f, factura.aplicarIva(21), 0.01);
    }
}