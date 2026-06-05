package vallegrande.edu.pe.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase para manejar la conexión a MySQL
 * Se conecta a la MISMA BD del sitio web y del CRUD maestro
 * BD: aaphal_db
 */
public class DatabaseConnection {

    // Configuración de conexión - MISMA BD COMPARTIDA
    private static final String URL = "jdbc:mysql://127.0.0.1:3307/aaphal_db";
    private static final String USER = "aaphal_user";
    private static final String PASSWORD = "aaphal1234";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    /**
     * Obtiene una conexión a la base de datos compartida
     * @return Connection si es exitosa, null si hay error
     */
    public static Connection getConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver MySQL no encontrado");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("Error: No se pudo conectar a la BD compartida");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Cierra la conexión a la BD
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}
