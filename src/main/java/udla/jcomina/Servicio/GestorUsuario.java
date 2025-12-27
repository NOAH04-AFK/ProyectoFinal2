package udla.jcomina.Servicio;

import udla.jcomina.Persistencia.ClienteDAO;
import udla.jcomina.Persistencia.RepartidorDAO;
import udla.jcomina.model.Cliente;
import udla.jcomina.model.Repartidor;
import udla.jcomina.model.estadoRepartidor;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class GestorUsuario {

    private ClienteDAO clienteDAO;
    private RepartidorDAO repartidorDAO;

    public GestorUsuario() {
        this.clienteDAO = new ClienteDAO();
        this.repartidorDAO = new RepartidorDAO();
    }

    public ClienteDAO getClienteDAO() {
        return clienteDAO;
    }

    public void setClienteDAO(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public RepartidorDAO getRepartidorDAO() {
        return repartidorDAO;
    }

    public void setRepartidorDAO(RepartidorDAO repartidorDAO) {
        this.repartidorDAO = repartidorDAO;
    }

    public void registrarCliente(Cliente cliente){
        if (cliente == null){
            System.out.println("Cliente invalido");
        }
        try{
            clienteDAO.insertarCliente(cliente);
        } catch (Exception e) {
            System.out.println("Error al registrar cliente" + e.getMessage());
        }
    }

    public Cliente buscarClienteId (int idPersona){
        try {
            return clienteDAO.buscarClientePorId(idPersona);
        } catch (Exception e){
            System.out.println("Error al buscar cliente");
            return null;
        }
    }

    public List<Cliente> listarClientes(){
        try {
            return clienteDAO.listarClientes();
        } catch (Exception e){
            return List.of();
        }
    }


    public void addRepartidor(Repartidor repartidor){
        try {
            if (repartidor == null){
                throw new Exception("Repartidor Invalido");
            }
            repartidorDAO.insertarRepartidor(repartidor);
        } catch (Exception e) {
            System.out.println("Error al registrar repartidor" + e.getMessage());
        }
    }

    public Repartidor buscarRepartidorId (int idPerosnas){
        try {
            return repartidorDAO.buscarRepartidorPorId(idPerosnas);
        } catch (Exception e){
            System.out.println("Error al buscar repartidor");
            return null;
        }

    }

    public List<Repartidor> listarRepartidores(){
        try {
            return repartidorDAO.listarRepartidores();
        } catch (Exception e){
            return List.of();
        }
    }

    public void actualizarEstadoRepartidor (int idPersona, estadoRepartidor estado){
        try {
            repartidorDAO.actualizarEstado(idPersona, estado);
        } catch (Exception e) {
            System.out.println("Error al actualizar el estado del repartidor");
        }
    }









}