package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

	//Esta función es para conectarnos a la base de datos, creamos el objeto de coneccion y le damos los parametros de conexion
	public static  String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static String URL = "jdbc:mysql://localhost:3306/bd_petstore";
	public static String USUARIO = "root";
	public static String PASSAWORD = "2556229";
	
	public static Connection conectarMySQL() {
        Connection conn = null;
        try {
        	//Establecer la conexión con la base de datos usando DriverManager,
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USUARIO, PASSAWORD);
            System.out.println("Conexión exitosa a la base de datos"); 
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
	
}  
