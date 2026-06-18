package com.examen.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    private Pedido pedido;
    private Producto productoBarato;
    private Producto productoCaro;

    @BeforeEach
    void setUp() {
        pedido = new Pedido("Cliente-123");
        productoBarato = new Producto("Lapicera", 50.0, 10);
        productoCaro = new Producto("Notebook", 1500.0, 5);
    }

    @Test
    void testAgregarProductoConStock() {
        pedido.agregarProducto(productoBarato);
        assertEquals(1, pedido.getProductos().size());
        assertEquals("Lapicera", pedido.getProductos().get(0).getNombre());
    }

    @Test
    void testAgregarProductoSinStockLanzaExcepcion() {
        Producto productoSinStock = new Producto("Teclado", 100.0, 0);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pedido.agregarProducto(productoSinStock);
        });

        assertEquals("El producto no tiene stock", exception.getMessage());
    }

    @Test
    void testCalcularTotalSinDescuento() {
        // Agregamos dos productos baratos (total: 100.0)
        pedido.agregarProducto(productoBarato);
        pedido.agregarProducto(productoBarato);
        
        double total = pedido.calcularTotal();
        
        assertEquals(100.0, total);
    }

    @Test
    void testCalcularTotalConDescuento() {
        // Agregamos un producto caro para superar los 1000 (total inicial: 1500.0)
        pedido.agregarProducto(productoCaro);
        
        double total = pedido.calcularTotal();
        
        // El total debería tener un 10% de descuento (1500 * 0.9 = 1350)
        assertEquals(1350.0, total);
    }
}
