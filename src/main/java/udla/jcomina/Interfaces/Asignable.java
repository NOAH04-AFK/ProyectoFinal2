package udla.jcomina.Interfaces;

import udla.jcomina.model.Repartidor;

public interface Asignable {
    boolean asignarpedido(int idPedido);
    boolean finalizarpedido(int idPedido);

    boolean asignarPedido(Repartidor repartidor);

    boolean finalizarPedido(Repartidor repartidor);
}
