package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

	public static  String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static String URL = "jdbc:mysql://localhost:3306/bd_petstore";
	public static String USUARIO = "root";
	public static String PASSAWORD = "2556229";
	
	public static Connection conectarMySQL() {
        Connection conn = null;
        try {
        	
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USUARIO, PASSAWORD);
            System.out.println("Conexión exitosa a la base de datos"); 
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
	
}  
