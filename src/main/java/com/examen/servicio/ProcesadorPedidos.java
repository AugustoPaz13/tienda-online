package com.examen.servicio;

import com.examen.dominio.Pedido;
import com.examen.dominio.Producto;

public class ProcesadorPedidos {
    
    private ServicioPago servicioPago;

    public ProcesadorPedidos(ServicioPago servicioPago) {
        this.servicioPago = servicioPago;
    }

    public boolean procesar(Pedido pedido) {
        if (pedido.getProductos().isEmpty()) {
            throw new IllegalStateException("No se puede procesar un pedido vacío");
        }

        double total = pedido.calcularTotal();
        
        boolean exito = servicioPago.procesarPago(pedido.getIdCliente(), total);
        
        if (exito) {
            pedido.setPagado(true);
            // Reducir stock de los productos
            for (Producto p : pedido.getProductos()) {
                p.reducirStock(1); // Asumimos 1 por simplicidad para el simulacro
            }
            return true;
        } else {
            return false;
        }
    }
}
