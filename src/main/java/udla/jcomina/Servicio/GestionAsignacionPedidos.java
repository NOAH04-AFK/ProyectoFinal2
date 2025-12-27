package udla.jcomina.Servicio;

import udla.jcomina.Interfaces.Asignable;
import udla.jcomina.model.Pedido;
import udla.jcomina.model.Repartidor;
import udla.jcomina.model.estadoPedido;
import udla.jcomina.model.estadoRepartidor;

import java.util.ArrayList;
import java.util.List;

public class GestionAsignacionPedidos implements Asignable {


    private GestorPedidos gestorPedidos;
    private GestorUsuario gestorUsuario;

    public GestionAsignacionPedidos(GestorUsuario gestorUsuario,GestorPedidos gestorPedidos) {
        this.gestorUsuario = gestorUsuario;
        this.gestorPedidos = gestorPedidos;
    }


    @Override
    public boolean asignarpedido(int idPedido) {
        Pedido pedido = gestorPedidos.buscarPedidoId(idPedido);
        if (pedido == null) {
            return false;
        }

        if (pedido.getEstadoPedido() != estadoPedido.PENDIENTE) {
            return false;
        }

        List<Repartidor> disponibles = obtenerDisponibles();
        if (disponibles.isEmpty()) {
            return false;
        }

        Repartidor repartidor = disponibles.get(0);

        pedido.setRepartidorAsignado(repartidor);
        pedido.setEstadoPedido(estadoPedido.ASIGNADO);

        gestorPedidos.asignarrepartido(
                pedido.getIdPedido(),
                repartidor.getIdPerosona()
        );

        gestorUsuario.actualizarEstadoRepartidor(
                repartidor.getIdPerosona(),
                estadoRepartidor.OCUPADO
        );

        return true;
    }


    @Override
    public boolean finalizarpedido(int idPedido){
        Pedido pedido = gestorPedidos.buscarPedidoId(idPedido);

        if (pedido == null){
            return false;
        }

        if (pedido.getEstadoPedido() != estadoPedido.ASIGNADO){
            return false;
        }

        Repartidor repartidor = pedido.getRepartidorAsignado();
        int idRepartidor = (repartidor != null) ? repartidor.getIdPerosona() : 0;

        pedido.setEstadoPedido(estadoPedido.ENTREGADO);
        gestorPedidos.marcarComoEntregado(idPedido);

        if (idRepartidor != 0){
            gestorUsuario.actualizarEstadoRepartidor(
                    idRepartidor,
                    estadoRepartidor.DISPONIBLE
            );
        }
        return true;
    }

    @Override
    public boolean asignarPedido(Repartidor repartidor) {
        return repartidor != null &&
                repartidor.getEstado() == estadoRepartidor.DISPONIBLE;
    }

    @Override
    public boolean finalizarPedido(Repartidor repartidor) {
        return repartidor != null &&
                repartidor.getEstado() == estadoRepartidor.OCUPADO;
    }


    public List<Repartidor> obtenerDisponibles() {
        List<Repartidor> disponibles = new ArrayList<>();

        List<Repartidor> todos = gestorUsuario.listarRepartidores();

        System.out.println("=== REPARTIDORES DESDE BD ===");
        for (Repartidor r : todos) {
            System.out.println(
                    "ID: " + r.getIdPerosona() +
                            " | Nombre: " + r.getNombre() +
                            " | Estado: " + r.getEstado()
            );

            if (r.getEstado() == estadoRepartidor.DISPONIBLE) {
                disponibles.add(r);
            }
        }

        System.out.println("DISPONIBLES: " + disponibles.size());
        return disponibles;
    }



}
