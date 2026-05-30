package main.EmpleadosDAL;

// Importamos librerias necesarias - DJDLA
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// Creamos la clase conexion que será la encargada de conectar con MySQL - DJDLA
public class Conexion {

    // Datos necesarios para la conexion - DJDLA
    private static String User = "root";
    private static String Password = "123456789";
    private static String Url = "jdbc:mysql://localhost:3306/Sistema";

    // Establecemos la conexion con la base de datos - DJDLA
    public Connection getConnection() {
        Connection conn = null;
        try {
            // Mandamos un mensaje de conexion exitosa - DJDLA
            conn = (Connection) DriverManager.getConnection(Url, User, Password);
            System.out.println("Conexion establecida");
        } catch (Exception e) {
            // Mostramos mensaje de error de conexion - DJDLA
            System.out.println("Error en la conexion: " + e);
        }
        return conn;
    }

    // Metodo para ejecutar sentencias de SQL - DJDLA
    // INSERT, UPDATE, DELETE - DJDLA
    // strSentenciaSQL sera la sentencia de SQL a ejecutar - DJDLA
    // conn Conexion sera el encargado de conectar con la base de datos - DJDLA
    public int EjecutarSentenciaSQL(String strSentenciaSQL, Connection conn) {
        // try catch en caso de error - DJDLA
        try {
            PreparedStatement pstm = conn.prepareStatement(strSentenciaSQL);
            pstm.execute();
            return 1;

        } catch (SQLException e) {
            System.out.println(e);
            return 0;
        }
    }

    // Metodo que ejecuta una consulta de SQL y devuelve los registros obtenidos - DJDLA
    // conn Conexion para conectar con la base de datos - DJDLA
    public ResultSet ConsultarRegistros(String strSentenciaSQL, Connection conn) {
        // try catch en caso de error - DJDLA
        try {
            PreparedStatement pstm = conn.prepareStatement(strSentenciaSQL);
            ResultSet respuesta = pstm.executeQuery();
            return respuesta;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}
