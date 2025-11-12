package app;

import domain.Cliente;
import domain.Producto;
import service.PanaderiaService;

public class Main {
    public static void main(String[] args) {
        System.out.println("PANADERIA");
        var service = new PanaderiaService();
        var cliente = new Cliente("Karen", "3005376829");
        var pedido = service.creaerPedido(cliente);

        service.agregarItem(pedido, Producto.CROISSANT, 6);
        service.agregarItem(pedido, Producto.PAN_CHOCLOATE, 2);

        System.out.println(service.resumen((pedido)));

        service.confirmar(pedido);
        System.out.println("Pedido confirmado: " + pedido.getEstado());
    }
}
