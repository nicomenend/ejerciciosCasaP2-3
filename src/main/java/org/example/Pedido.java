package org.example;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<DetallePedido> detalles;

    public Pedido() {
        detalles = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        detalles.add(new DetallePedido(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido detalle : detalles) {
            total += detalle.calcularSubtotal();
        }
        return total;
    }

    public int cantidadDetalles() {
        return detalles.size();
    }

    public boolean eliminarDetalle(int indice) {
        if (indice >= 0 && indice < detalles.size()) {
            detalles.remove(indice);
            return true;
        }
        return false;
    }

    public String mostrarResumen() {
        String resumen = "";
        for (int i = 0; i < detalles.size(); i++) {
            resumen += i + ". " + detalles.get(i).mostrarInformacion() + "\n";
        }
        resumen += "Total: $" + calcularTotal();
        return resumen;
    }
}