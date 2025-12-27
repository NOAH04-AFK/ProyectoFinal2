package udla.jcomina.Persistencia;

import udla.jcomina.Interfaces.Persistible;
import udla.jcomina.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO implements Persistible {

    @Override
    public void insertar(Object obj) throws Exception {
        if (obj instanceof Pedido) {
            insertarPedido((Pedido) obj);
        }
    }

    @Override
    public void actualizar(Object obj) throws Exception {
        if (obj instanceof Pedido) {
            Pedido p = (Pedido) obj;
            if (p.getRepartidorAsignado() != null) {
                asignarRepartidor(
                        p.getIdPedido(),
                        p.getRepartidorAsignado().getIdPerosona()
                );
            }
        }
    }

    @Override
    public void eliminar(int id) throws Exception {
        eliminarPedidoBD(id);
    }

    @Override
    public List<Object> listar() throws Exception {
        return new ArrayList<>(listarPedidos());
    }

    public void insertarPedido(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedido (direccion_entrega, estado, prioridad, id_cliente, id_repartidor) VALUES (?,?,?,?,?)";

        try (Connection con = ConexionMysql.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pedido.getDireccionEntrega());
            ps.setString(2, pedido.getEstadoPedido().name());
            ps.setString(3, pedido.getPrioridad().name());
            ps.setInt(4, pedido.getCliente().getIdPerosona());

            if (pedido.getRepartidorAsignado() != null) {
                ps.setInt(5, pedido.getRepartidorAsignado().getIdPerosona());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                pedido.setIdPedido(rs.getInt(1));
            }
        }
    }

    public List<Pedido> listarPedidos() throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();

        String sql = """
        SELECT p.*,
           c.idCliente,
           c.nombre,
           c.telefono,
           c.cedula,
           c.email,
           c.direccion,
           c.sector,
           r.idRepartidor,
           r.nombre AS nombre_repartidor
        FROM pedido p
        JOIN cliente c ON p.id_cliente = c.idCliente
        LEFT JOIN repartidor r ON p.id_repartidor = r.idRepartidor
        """;


        try (Connection conn = ConexionMysql.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("idCliente"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getInt("cedula"),
                        rs.getString("email"),
                        rs.getString("direccion"),
                        Zona.valueOf(rs.getString("sector").toUpperCase())
                );


                Repartidor repartidor = null;
                int idRep = rs.getInt("id_repartidor");
                if (idRep != 0) {
                    repartidor = new Repartidor(
                            idRep,
                            rs.getString("nombre_repartidor")
                    );
                }

                Pedido pedido = new Pedido(
                        rs.getInt("idPedido"),
                        rs.getString("direccion_entrega"),
                        estadoPedido.valueOf(rs.getString("estado")),
                        prioridad.valueOf(rs.getString("prioridad")),
                        cliente,
                        repartidor
                );

                pedidos.add(pedido);
            }
        }
        return pedidos;
    }

    public Pedido buscarPedido(int idPedido) throws SQLException {
        String sql = "SELECT * FROM pedido WHERE idPedido = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPedido);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    Cliente cliente = new Cliente(rs.getInt("id_cliente"));

                    Repartidor repartidor = null;
                    int idRepartidor = rs.getInt("id_repartidor");
                    if (idRepartidor != 0) {
                        repartidor = new Repartidor(idRepartidor);
                    }

                    return new Pedido(
                            rs.getInt("idPedido"),
                            rs.getString("direccion_entrega"),
                            estadoPedido.valueOf(rs.getString("estado")),
                            prioridad.valueOf(rs.getString("prioridad")),
                            cliente,
                            repartidor
                    );
                }
            }
        }
        return null;
    }

    public void asignarRepartidor(int idPedido, int idRepartidor) throws SQLException {
        String sql = "UPDATE pedido SET id_repartidor = ?, estado = ? WHERE idPedido = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idRepartidor);
            ps.setString(2, estadoPedido.ASIGNADO.name());
            ps.setInt(3, idPedido);
            ps.executeUpdate();
        }
    }

    public void marcarentregado(int idPedido) throws SQLException {
        String sql = "UPDATE pedido SET estado = ? WHERE idPedido = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estadoPedido.ENTREGADO.name());
            ps.setInt(2, idPedido);
            ps.executeUpdate();
        }
    }

    public void eliminarPedidoBD(int idPedido) throws SQLException {
        String sql = "DELETE FROM pedido WHERE idPedido = ?";

        try (Connection conn = ConexionMysql.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            ps.executeUpdate();
        }
    }
}
