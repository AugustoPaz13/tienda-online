package com.examen.dominio;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String idCliente;
    private List<Producto> productos;
    private boolean pagado;

    public Pedido(String idCliente) {
        this.idCliente = idCliente;
        this.productos = new ArrayList<>();
        this.pagado = false;
    }

    public void agregarProducto(Producto producto) {
        if (producto.getStock() <= 0) {
            throw new IllegalArgumentException("El producto no tiene stock");
        }
        this.productos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        
        // Aplicar descuento del 10% si el total supera los 1000
        if (total > 1000) {
            total = total * 0.90;
        }
        
        return total;
    }

    public boolean isPagado() {
        return pagado;
    }

    public void setPagado(boolean pagado) {
        this.pagado = pagado;
    }

    public List<Producto> getProductos() {
        return productos;
    }
    
    public String getIdCliente() {
        return idCliente;
    }
}
