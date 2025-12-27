package udla.jcomina.Servicio;

import udla.jcomina.Persistencia.PedidoDAO;
import udla.jcomina.model.Pedido;
import udla.jcomina.model.estadoPedido;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GestorPedidos {
    private PedidoDAO pedidoDAO;

    public GestorPedidos() {
        this.pedidoDAO = new PedidoDAO();
    }

    public void crearPedido(Pedido pedido){
        try{
            pedido.setEstadoPedido(estadoPedido.PENDIENTE);
            pedidoDAO.insertarPedido(pedido);
        } catch (Exception e){
            e.printStackTrace();
        }

    }


    public Pedido buscarPedidoId(int idPedido){
        try {
            return pedidoDAO.buscarPedido(idPedido);
        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }


    public List<Pedido> obtenerPedidosPendientes(){
        try {
            return pedidoDAO.listarPedidos().stream().filter(pedido -> pedido.getEstadoPedido() == estadoPedido.PENDIENTE).collect(Collectors.toList());
        } catch (Exception e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void asignarrepartido(int idPedido, int idRepartido){
        try {
            pedidoDAO.asignarRepartidor(idPedido,idRepartido);
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void marcarComoEntregado(int idPedido){
        try {
            pedidoDAO.marcarentregado(idPedido);
        } catch (Exception e){
            e.printStackTrace();
        }

    }

    public List<Pedido> listarTodos(){
        try {
            return pedidoDAO.listarPedidos();
        } catch (Exception e){
            return List.of();
        }
    }



    public void actualizarPedido(Pedido pedido) throws Exception{
        if (pedido == null){
            throw new Exception("El pedido no puede ser nulo");
        }

        if (pedido.getEstadoPedido() == estadoPedido.ENTREGADO){
            throw new Exception("No se puede editar un pedido entregado");
        }
        pedidoDAO.actualizar(pedido);
    }


    public void eliminarPedido(int idPedido) throws Exception{
        pedidoDAO.eliminarPedidoBD(idPedido);
    }


}
