package udla.jcomina.Persistencia;

import udla.jcomina.Interfaces.Persistible;
import udla.jcomina.model.Cliente;
import udla.jcomina.model.Zona;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements Persistible {

    @Override
    public void insertar(Object obj) throws Exception {
        if (obj instanceof Cliente) {
            insertarCliente((Cliente) obj);
        }
    }

    @Override
    public void actualizar(Object obj) throws Exception {
        if (obj instanceof Cliente) {
            actualizarCliente((Cliente) obj);
        }
    }

    @Override
    public void eliminar(int id) throws Exception {
        eliminarCliente(id);
    }

    @Override
    public List<Object> listar() throws Exception {
        return new ArrayList<>(listarClientes());
    }


    public void insertarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (nombre, telefono, cedula, email, direccion, sector) VALUES (?,?,?,?,?,?)";

        try (Connection con = ConexionMysql.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setInt(3, cliente.getCedula());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getDireccion());
            ps.setString(6, cliente.getSectordondevive().name());

            ps.executeUpdate();

            // 🔑 obtener ID autogenerado
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setIdPerosona(rs.getInt(1));
                }
            }
        }
    }


    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try (Connection conn = ConexionMysql.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getInt("cedula"),
                        rs.getString("email"),
                        rs.getString("direccion"),
                        Zona.valueOf(rs.getString("sector").toUpperCase())
                );

                cliente.setIdPerosona(rs.getInt("idCliente"));
                clientes.add(cliente);
            }
        }
        return clientes;
    }


    public Cliente buscarClientePorId(int idCliente) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE idCliente = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente(
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getInt("cedula"),
                            rs.getString("email"),
                            rs.getString("direccion"),
                            Zona.valueOf(rs.getString("sector").toUpperCase())
                    );

                    cliente.setIdPerosona(rs.getInt("idCliente"));
                    return cliente;
                }
            }
        }
        return null;
    }


    public void actualizarCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nombre = ?, telefono = ?, cedula = ?, email = ?, direccion = ?, sector = ? WHERE idCliente = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setInt(3, cliente.getCedula());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getDireccion());
            ps.setString(6, cliente.getSectordondevive().name());
            ps.setInt(7, cliente.getIdPerosona());

            ps.executeUpdate();
        }
    }


    public void eliminarCliente(int idCliente) throws SQLException {
        String sql = "DELETE FROM cliente WHERE idCliente = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.executeUpdate();
        }
    }
}
