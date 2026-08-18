package cl.speedfast.model;

public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    /**
     *Sobreescribe el metodo de la clase pedido
     * Valida el peso y embalaje de la encomienda
     */
    @Override
    public void asignarRepartidor() {
        System.out.println("Buscando repartidor apto para el peso y embalaje...");
    }

    /**
     * Sobrecarga el metodo asignarRepartidor
     * Valida el peso y embalaje de la encomienda
     * y recibe el nombre del repartidor asignado
     *
     * @param nombreRepartidor nombre del repartidor asignado
     */
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Peso y embalaje validados... OK");
        System.out.println("Pedido asignado a " + nombreRepartidor);
    }

}
