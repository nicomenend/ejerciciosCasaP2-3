package org.example;

public class DetallePedido {
    private Producto producto;
    private int cantidad;

    public DetallePedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public String mostrarInformacion() {
        return "Producto: " + producto.getNombre() + ", Precio: $" + producto.getPrecio()
                + ", Cantidad: " + cantidad + ", Subtotal: $" + calcularSubtotal();
    }
}