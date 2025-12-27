package udla.jcomina.Interfaces;

import udla.jcomina.model.Repartidor;

import java.util.List;

public interface Persistible {
    public void insertar(Object objeto)throws Exception;
    public void actualizar(Object objeto)throws Exception;
    public void eliminar(int id)throws Exception;
    List<Object> listar()throws Exception;
}
