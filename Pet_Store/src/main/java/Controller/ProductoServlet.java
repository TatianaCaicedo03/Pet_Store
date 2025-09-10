package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import modelo.Conexion;
import modelo.Producto;

/**
 * Servlet implementation class MyServlet
 */
@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ProductoServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	//Metodo  que el contenedor llama cuando llega una peticion HTTP POST
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recuperar parámetros del formulario
		String codigo_barras = request.getParameter("codigo_barras");
		String nombre_producto = request.getParameter("nombre_producto");
		String marca = request.getParameter("marca");
		String precio = request.getParameter("precio");
		// Producto producto = new Producto(codigo_barras, nombre_producto,
		// marca,precio);
    
		try (Connection conn = Conexion.conectarMySQL()) {
			//si el objeto coneccion conecta a la base de datos se da el script de de el inset y se insertan los datos del formulario
			//a la base de datos y se registran.
			String sql = "Insert into tbl_productos (codigo_barras,nombre_producto,marca,precio)VALUES (?,?,?,?)";
			PreparedStatement pst = conn.prepareStatement(sql);
			pst = conn.prepareStatement(sql);
			pst.setInt(1, Integer.parseInt(codigo_barras));
			pst.setString(2, nombre_producto);
			pst.setString(3, marca);
			pst.setString(4, precio);

			int filas = pst.executeUpdate();

			if (filas > 0) {
				response.getWriter().print("Producto resgistrado en la base de datos");
				
				
				
				
				
				//en caso de que la funcion no se cumpla se envian los sigientes mensajes o ExCEPTIONES.
				
			} else {
				response.getWriter().print("No se pudo registar el producto");
			}

		} catch (Exception e) {
			e.printStackTrace();
			;
			response.getWriter().print("Error al registrar el producto." + e.getMessage());
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);

	}

}
