package Capa_Datos;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 * Clase encargada de gestionar la conexión con la base de datos
 * y de ejecutar las sentencias SQL.
 * Esta clase forma parte de la Capa de Datos en la arquitectura de 3 capas.
 */
public class Conexion {
    
    // Propiedades de la conexión a la base de datos
    private final String url = "jdbc:mysql://localhost:3306/ventas";
    private final String user = "root";
    private final String pwd = "";
    
    /**
     * Constructor de la clase Conexion.
     */
    public Conexion() {
    }
    
    /**
     * Ejecuta una sentencia SQL de tipo SELECT (consulta)
     * y retorna un conjunto de resultados.
     * * @param Cad La cadena SQL que contiene la consulta SELECT.
     * @return Un objeto ResultSet con los resultados de la consulta,
     * o null si ocurre un error.
     */
    public ResultSet Listar(String Cad) {
        try {
            // Establece la conexión con la base de datos
            Connection cn = DriverManager.getConnection(url, user, pwd);
            // Prepara la sentencia SQL
            PreparedStatement da = cn.prepareStatement(Cad);
            // Ejecuta la consulta y obtiene los resultados
            ResultSet tbl = da.executeQuery();
            return tbl;
        } catch (SQLException e) {
            // Maneja la excepción y muestra un mensaje de error
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }
    }
    
    /**
     * Ejecuta una sentencia SQL de tipo INSERT, UPDATE o DELETE
     * y retorna un mensaje con el número de filas afectadas.
     * * @param Cad La cadena SQL que contiene la sentencia a ejecutar.
     * @return Un String que indica el número de filas afectadas
     * o un mensaje de error si la ejecución falla.
     */
    public String Ejecutar(String Cad) {
        try {
            // Establece la conexión con la base de datos
            Connection cn = DriverManager.getConnection(url, user, pwd);
            // Prepara la sentencia SQL
            PreparedStatement da = cn.prepareStatement(Cad);
            // Ejecuta la sentencia y obtiene el número de filas afectadas
            int r = da.executeUpdate();
            return "Se afectaron " + r + " filas";
        } catch (SQLException e) {
            // Maneja la excepción y muestra y retorna un mensaje de error
            JOptionPane.showMessageDialog(null, "Error " + e.getMessage());
            return "Error " + e.getMessage();
        }
    }
}