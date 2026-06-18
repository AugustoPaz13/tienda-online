package com.examen.servicio;

import com.examen.dominio.Pedido;
import com.examen.dominio.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProcesadorPedidosTest {

    @Mock
    private ServicioPago servicioPagoMock;

    @InjectMocks
    private ProcesadorPedidos procesadorPedidos;

    private Pedido pedido;
    private Producto producto;

    @BeforeEach
    void setUp() {
        pedido = new Pedido("Cliente-999");
        producto = new Producto("Mouse", 200.0, 5);
        pedido.agregarProducto(producto);
    }

    @Test
    void testProcesarPedidoPagoExitoso() {
        // Arrange (Preparación)
        // Simulamos que el servicio de pago siempre devuelve true para cualquier monto
        when(servicioPagoMock.procesarPago(eq("Cliente-999"), anyDouble())).thenReturn(true);

        // Act (Ejecución)
        boolean resultado = procesadorPedidos.procesar(pedido);

        // Assert (Verificación)
        assertTrue(resultado, "El procesamiento debe ser exitoso");
        assertTrue(pedido.isPagado(), "El pedido debe estar marcado como pagado");
        assertEquals(4, producto.getStock(), "El stock del producto debió reducirse en 1");
        
        // Verificamos que se haya llamado al mock exactamente 1 vez
        verify(servicioPagoMock, times(1)).procesarPago(eq("Cliente-999"), anyDouble());
    }

    @Test
    void testProcesarPedidoPagoRechazado() {
        // Arrange
        // Simulamos que el servicio de pago rechaza el pago
        when(servicioPagoMock.procesarPago(anyString(), anyDouble())).thenReturn(false);

        // Act
        boolean resultado = procesadorPedidos.procesar(pedido);

        // Assert
        assertFalse(resultado, "El procesamiento debe fallar");
        assertFalse(pedido.isPagado(), "El pedido NO debe estar marcado como pagado");
        assertEquals(5, producto.getStock(), "El stock NO debió reducirse");
        
        // Verificamos la interacción
        verify(servicioPagoMock).procesarPago(anyString(), anyDouble());
    }

    @Test
    void testProcesarPedidoVacioLanzaExcepcion() {
        // Arrange
        Pedido pedidoVacio = new Pedido("Cliente-000");

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            procesadorPedidos.procesar(pedidoVacio);
        });

        // Verificamos que el mock NUNCA fue llamado si falló antes
        verify(servicioPagoMock, never()).procesarPago(anyString(), anyDouble());
    }
}
