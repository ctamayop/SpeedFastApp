package cl.speedfast.model;

public class PedidoExpress extends Pedido {

    public PedidoExpress(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    /**
     * Sobreescribe el metodo de la clase pedido
     * Asigna el repartidor mas cercano con disponibilidad inmediata
     */
    @Override
    public void asignarRepartidor() {
        System.out.println("Buscando repartidor cercano con disponibilidad inmediata...");
    }

    /**
     * Sobrecarga el metodo asignarRepartidor
     * Valida la cercanía y disponibilidad inmediata del repartidor
     * y recibe el nombre del repartidor asignado
     *
     * @param nombreRepartidor nombre del repartidor asignado.
     */
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Repartidor cercano con disponibilidad inmediata... OK");
        System.out.println("Pedido asignado a " + nombreRepartidor);
    }

}
