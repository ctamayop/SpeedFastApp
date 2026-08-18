package cl.speedfast.app;

import cl.speedfast.model.Pedido;
import cl.speedfast.model.PedidoComida;
import cl.speedfast.model.PedidoEncomienda;
import cl.speedfast.model.PedidoExpress;

public class Main {

    public static void main(String[] args) {

        // Creación de los distintos tipos de pedidos
        PedidoComida pedidoComida =
                new PedidoComida(1, "Los Alamos 123", "Comida");

        PedidoEncomienda pedidoEncomienda =
                new PedidoEncomienda(2, "Los Alerces 456", "Encomienda");

        PedidoExpress pedidoExpress =
                new PedidoExpress(3, "Las Acacias 789", "Express");


        Pedido pedido1 = pedidoComida;
        Pedido pedido2 = pedidoEncomienda;
        Pedido pedido3 = pedidoExpress;


        // Pedido de comida
        System.out.println("[Pedido Comida]");
        pedido1.asignarRepartidor();
        pedidoComida.asignarRepartidor("Ernesto Fernandez");


        // Pedido de encomienda
        System.out.println("\n[Pedido Encomienda]");
        pedido2.asignarRepartidor();
        pedidoEncomienda.asignarRepartidor("Belen Vargas");


        // Pedido express
        System.out.println("\n[Pedido Express]");
        pedido3.asignarRepartidor();
        pedidoExpress.asignarRepartidor("Rosario Muñoz");
    }

}