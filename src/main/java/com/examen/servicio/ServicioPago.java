package com.examen.servicio;

public interface ServicioPago {
    /**
     * Procesa un pago.
     * @param idCliente el id del cliente
     * @param monto el monto a cobrar
     * @return true si el pago fue exitoso, false en caso contrario
     */
    boolean procesarPago(String idCliente, double monto);
}
