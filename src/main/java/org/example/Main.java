package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Producto laptop = new Producto("Laptop", 750);
        Producto mouse = new Producto("Mouse", 15);
        Producto teclado = new Producto("Teclado", 25);
        Producto monitor = new Producto("Monitor", 180);

        Pedido pedido = new Pedido();
        pedido.agregarProducto(laptop, 1);
        pedido.agregarProducto(mouse, 2);
        pedido.agregarProducto(teclado, 1);
        pedido.agregarProducto(monitor, 2);

        System.out.println(pedido.mostrarResumen());
        System.out.println("Total: $" + pedido.calcularTotal());
        System.out.println("Cantidad de detalles: " + pedido.cantidadDetalles());

        System.out.println("Eliminar índice 1: " + pedido.eliminarDetalle(1));
        System.out.println("Eliminar índice 10: " + pedido.eliminarDetalle(10));

        System.out.println(pedido.mostrarResumen());
        System.out.println("Cantidad de detalles: " + pedido.cantidadDetalles());
    }
}