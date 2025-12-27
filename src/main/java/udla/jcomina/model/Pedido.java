package udla.jcomina.model;

public class Pedido {
    private int idPedido;
    private String direccionEntrega;
    private estadoPedido estadoPedido;
    private prioridad prioridad;
    private Cliente cliente;
    private Repartidor repartidorAsignado;


    public Pedido(String direccionEntrega, estadoPedido estadoPedido, prioridad prioridad, Cliente cliente, Repartidor repartidorAsignado) {
        this.direccionEntrega = direccionEntrega;
        this.estadoPedido = estadoPedido;
        this.prioridad = prioridad;
        this.cliente = cliente;
        this.repartidorAsignado = repartidorAsignado;
    }


    public Pedido(int idPedido, String direccionEntrega, estadoPedido estado, prioridad prioridad, Cliente cliente, Repartidor repartidor) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.estadoPedido = estado;
        this.prioridad = prioridad;
        this.cliente = cliente;
        this.repartidorAsignado = repartidor;
    }


    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public estadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(estadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public Repartidor getRepartidorAsignado() {
        return repartidorAsignado;
    }

    public void setRepartidorAsignado(Repartidor repartidorAsignado) {
        this.repartidorAsignado = repartidorAsignado;
    }

    public String toString(){
        return "Pedido{" +
                "id: " + idPedido +
                ", direccionEntrega: " + direccionEntrega +
                ", estadoPedido: " + estadoPedido +
                ", prioridad: " + prioridad +
                ", cliente: " + cliente +
                ", repartidorAsignado: " + (repartidorAsignado!= null ? repartidorAsignado.getNombre() : "No asignado") +
                '}';
    }






}
