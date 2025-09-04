package Controller;

import java.sql.Connection;
import java.sql.SQLException;

import modelo.Conexion;

public class pruebaConexion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Conexion conexion = new Conexion();
		try {
			Connection conn = conexion.conectarMySQL();
			if (conn != null) {
				System.out.println("Conexión exitosa a la base de datos");
				conn.close(); // Cierra la conexión
			} else {
				System.out.println("Error al conectar a la base de datos");
			}
		} catch (SQLException e) {
			System.out.println("Error al cerrar la conexión: " + e.getMessage());
		}
	}

	public static class ConexionMySQL { // Clase para la conexión
		// ... (código de conexión como se muestra en la respuesta anterior)
	}

}
