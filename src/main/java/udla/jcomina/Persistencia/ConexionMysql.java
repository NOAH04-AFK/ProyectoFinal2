package udla.jcomina.Persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMysql {

    private static final String Url = "jdbc:mysql://localhost:3306/proyecto_repartos?useSSL=false&serverTimezone=UTC";
    private static final String User = "root";
    private static final String Password = "sapo";

    private static Connection connection;

    private ConexionMysql() {
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(Url, User, Password);
        }
        return connection;
    }

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

}
