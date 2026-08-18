package cl.speedfast.model;

public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    /**
     * Sobreescribe metodo de la clase Pedido
     * Asigna un repartidor con mochila termica
     */
    @Override
    public void asignarRepartidor() {
        System.out.println("Buscando repartidor con mochila térmica...");
    }

    /**
     * Sobrecarga el metodo asignarRepartidor
     * Valida que el repartidor cuente con mochila termica
     * y recibe el nombre del repartidor asignado
     *
     * @param nombreRepartidor nombre del repartidor asignado.
     */
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Repartidor con mochila térmica disponible... OK");
        System.out.println("Pedido asignado a " + nombreRepartidor);
    }

}
