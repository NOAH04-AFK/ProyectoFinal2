package udla.jcomina.Persistencia;

import udla.jcomina.Interfaces.Persistible;
import udla.jcomina.model.Repartidor;
import udla.jcomina.model.Zona;
import udla.jcomina.model.TipoVehiculo;
import udla.jcomina.model.estadoRepartidor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepartidorDAO implements Persistible {

    @Override
    public void insertar(Object obj) throws Exception {
        if (obj instanceof Repartidor) {
            insertarRepartidor((Repartidor) obj);
        }
    }

    @Override
    public void actualizar(Object obj) throws Exception {
        if (obj instanceof Repartidor) {
            actualizarRepartidor((Repartidor) obj);
        }
    }

    @Override
    public void eliminar(int id) throws Exception {
        eliminarRepartidor(id);
    }

    @Override
    public List<Object> listar() throws Exception {
        return new ArrayList<>(listarRepartidores());
    }


    public void insertarRepartidor(Repartidor repartidor) throws SQLException {
        String sql = "INSERT INTO repartidor (nombre, telefono, cedula, zona, vehiculo, estado) VALUES (?,?,?,?,?,?)";

        try (Connection con = ConexionMysql.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, repartidor.getNombre());
            ps.setString(2, repartidor.getTelefono());
            ps.setInt(3, repartidor.getCedula());
            ps.setString(4, repartidor.getLugar().name());
            ps.setString(5, repartidor.getVehiculo().name());
            ps.setString(6, repartidor.getEstado().name());

            ps.executeUpdate();


            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    repartidor.setIdPerosona(rs.getInt(1));
                }
            }
        }
    }


    public List<Repartidor> listarRepartidores() throws SQLException {
        List<Repartidor> repartidores = new ArrayList<>();
        String sql = "SELECT * FROM repartidor";

        try (Connection conn = ConexionMysql.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Repartidor r = new Repartidor(
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getInt("cedula"),
                        Zona.valueOf(rs.getString("zona").toUpperCase()),
                        TipoVehiculo.valueOf(rs.getString("vehiculo").toUpperCase()),
                        estadoRepartidor.valueOf(rs.getString("estado").toUpperCase())
                );

                r.setIdPerosona(rs.getInt("idRepartidor"));
                repartidores.add(r);
            }
        }
        return repartidores;
    }

    public List<Repartidor> obtenerDisponibles() throws SQLException {
        List<Repartidor> lista = new ArrayList<>();

        String sql = "SELECT * FROM repartidor WHERE estado = 'DISPONIBLE'";

        try (Connection conn = ConexionMysql.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Repartidor r = new Repartidor(
                        rs.getInt("idRepartidor"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getInt("cedula"),
                        Zona.valueOf(rs.getString("zona")),
                        TipoVehiculo.valueOf(rs.getString("vehiculo")),
                        estadoRepartidor.valueOf(rs.getString("estado"))
                );
                lista.add(r);
            }
        }
        return lista;
    }



    public Repartidor buscarRepartidorPorId(int idRepartidor) throws SQLException {
        String sql = "SELECT * FROM repartidor WHERE idRepartidor = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idRepartidor);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Repartidor r = new Repartidor(
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getInt("cedula"),
                            Zona.valueOf(rs.getString("zona").toUpperCase()),
                            TipoVehiculo.valueOf(rs.getString("vehiculo").toUpperCase()),
                            estadoRepartidor.valueOf(rs.getString("estado").toUpperCase())
                    );

                    r.setIdPerosona(rs.getInt("idRepartidor"));
                    return r;
                }
            }
        }
        return null;
    }


    public void actualizarRepartidor(Repartidor repartidor) throws SQLException {
        String sql = "UPDATE repartidor SET nombre = ?, telefono = ?, zona = ?, vehiculo = ?, estado = ? WHERE idRepartidor = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, repartidor.getNombre());
            ps.setString(2, repartidor.getTelefono());
            ps.setString(3, repartidor.getLugar().name());
            ps.setString(4, repartidor.getVehiculo().name());
            ps.setString(5, repartidor.getEstado().name());
            ps.setInt(6, repartidor.getIdPerosona());

            ps.executeUpdate();
        }
    }


    public void actualizarEstado(int idRepartidor, estadoRepartidor estado) throws SQLException {
        String sql = "UPDATE repartidor SET estado = ? WHERE idRepartidor = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado.name());
            ps.setInt(2, idRepartidor);
            ps.executeUpdate();
        }
    }


    public void eliminarRepartidor(int idRepartidor) throws SQLException {
        String sql = "DELETE FROM repartidor WHERE idRepartidor = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idRepartidor);
            ps.executeUpdate();
        }
    }
}
