package cl.speedfast.model;

public class Pedido {

        private int idPedido;
        private String direccionEntrega;
        private String tipoPedido;


    public Pedido(int idPedido, String direccionEntrega, String tipoPedido) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipoPedido = tipoPedido;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public String getTipoPedido() {
        return tipoPedido;
    }

    /**
     *Metodo general para asignar repartidor
     *Esta version no recibe parametros y muestra un mensaje basico.
     */
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor...");
    }

}
