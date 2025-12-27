package udla.jcomina.Servicio;

import udla.jcomina.model.*;

import java.util.List;

public class SistemaReparto {

    private GestorUsuario gestorUsuario;
    private GestorPedidos gestorPedidos;
    private GestionAsignacionPedidos gestionAsignacionPedidos;

    public SistemaReparto() {
        this.gestorUsuario = new GestorUsuario();
        this.gestorPedidos = new GestorPedidos();
        this.gestionAsignacionPedidos = new GestionAsignacionPedidos(gestorUsuario, gestorPedidos);
    }



    public void registrarClientes(Cliente cliente) throws Exception {
        if (cliente == null) {
            throw new Exception("Cliente inválido");
        }
        gestorUsuario.registrarCliente(cliente);
    }

    public List<Cliente> listarClientes() {
        return gestorUsuario.listarClientes();
    }

    public Cliente buscarCliente(int id) throws Exception {
        Cliente cliente = gestorUsuario.buscarClienteId(id);
        if (cliente == null) {
            throw new Exception("Cliente no existe");
        }
        return cliente;
    }

    public void editarCliente(Cliente cliente) throws Exception {
        if (cliente == null) {
            throw new Exception("Cliente inválido");
        }
        gestorUsuario.getClienteDAO().actualizar(cliente);
    }

    public void eliminarCliente(int idCliente) throws Exception {
        gestorUsuario.getClienteDAO().eliminar(idCliente);
    }



    public void registrarRepartidores(Repartidor repartidor) throws Exception {
        if (repartidor == null) {
            throw new Exception("Repartidor inválido");
        }
        gestorUsuario.addRepartidor(repartidor);
    }

    public List<Repartidor> listarRepartidores() {
        return gestorUsuario.listarRepartidores();
    }

    public Repartidor buscarRepartidor(int id) throws Exception {
        Repartidor r = gestorUsuario.buscarRepartidorId(id);
        if (r == null) {
            throw new Exception("Repartidor no existe");
        }
        return r;
    }

    public void editarRepartidor(Repartidor repartidor) throws Exception {
        if (repartidor == null) {
            throw new Exception("Repartidor inválido");
        }
        gestorUsuario.getRepartidorDAO().actualizar(repartidor);
    }

    public void cambiarEstadoRepartidor(int idRepartidor, estadoRepartidor estado) throws Exception {
        gestorUsuario.actualizarEstadoRepartidor(idRepartidor, estado);
    }

    public void eliminarRepartidor(int idRepartidor) throws Exception {
        gestorUsuario.getRepartidorDAO().eliminar(idRepartidor);
    }



    public void crearPedido(Pedido pedido) throws Exception {
        if (pedido == null || pedido.getCliente() == null) {
            throw new Exception("Pedido inválido");
        }
        gestorPedidos.crearPedido(pedido);
    }

    public Pedido buscarPedido(int idPedido) throws Exception {
        Pedido pedido = gestorPedidos.buscarPedidoId(idPedido);
        if (pedido == null) {
            throw new Exception("Pedido no existe");
        }
        return pedido;
    }

    public List<Pedido> listarPedidosPendientes() {
        return gestorPedidos.obtenerPedidosPendientes();
    }

    public List<Pedido> listarTodosPedidos() {
        return gestorPedidos.listarTodos();
    }

    public void editarPedido(Pedido pedido) throws Exception {
        if (pedido == null) {
            throw new Exception("Pedido inválido");
        }

        if (pedido.getEstadoPedido() == estadoPedido.ENTREGADO) {
            throw new Exception("No se puede editar un pedido entregado");
        }

        gestorPedidos.actualizarPedido(pedido);
    }

    public void eliminarPedido(int idPedido) throws Exception {
        gestorPedidos.eliminarPedido(idPedido);
    }

    public void asignarPedido(int idPedido) throws Exception {
        boolean asignado = gestionAsignacionPedidos.asignarpedido(idPedido);
        if (!asignado) {
            throw new Exception("No hay repartidores disponibles");
        }
    }

    public void marcarcomoEntregado(int idPedido) throws Exception {
        boolean entregado = gestionAsignacionPedidos.finalizarpedido(idPedido);
        if (!entregado) {
            throw new Exception("No se puede marcar como entregado");
        }
    }
}
