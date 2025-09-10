package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.NotificacionCorreo;
import modelo.Producto;

import java.io.IOException;

import ClasesDAO.ProductoDAO;

/**
 * Servlet implementation class ActualizarProductoServlet
 */
@WebServlet("/ActualizarProductoServlet")
public class ActualizarProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ActualizarProductoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		

        int codigo_barras = Integer.parseInt(request.getParameter("codigo_barras"));
        String nombre_producto = request.getParameter("nombre_producto");
        String marca = request.getParameter("marca");
        String precio = request.getParameter("precio");

        Producto p = new Producto(codigo_barras, nombre_producto, marca, precio);
        ProductoDAO dao = new ProductoDAO();

        if (dao.actualizar(p)) {
            // Manda mensaje a la misma vista
            request.setAttribute("mensaje", "✅ Producto actualizado correctamente");
            
           // NotificacionCorreo  ntf =  new NotificacionCorreo();
          //  String cuerpo = String.format("Nombre : s%" + nombre_producto) + "Nombre : s%" + codigo_barras;
            
           // ntf.enviarNotificacion("Se ha actualizado el producto: ", cuerpo);
            
        } else {
            request.setAttribute("mensaje", "❌ Error al actualizar el producto");
        }

        // Vuelve al JSP de producto
        request.getRequestDispatcher("/vista/Producto.jsp").forward(request, response);
    }
		    
}


