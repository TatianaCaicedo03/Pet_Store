package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import ClasesDAO.ProductoDAO;

@WebServlet("/EliminarProducto")

public class EliminarProducto extends HttpServlet {
	private static final long serialVersionUID = 1L;
	ProductoDAO dao = new ProductoDAO();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
//Funcion que nos permite eliminar un producto en la base de datos desde el proyecto web,
//Donde si esta funcion no se cumple segun en el Dao.eliminar,  entonces manda Excptiones impidiendo esta accion
		try {
			int codigo_barras = Integer.parseInt(request.getParameter("codigo_barras"));
			boolean eliminado = dao.eliminar(codigo_barras);

			if (eliminado) {
				request.setAttribute("mensaje", " Producto con código " + codigo_barras + " eliminado correctamente.");
			} else {
				request.setAttribute("mensaje", " No existe producto con el código " + codigo_barras + ".");
			}

			request.getRequestDispatcher("index.jsp").forward(request, response);

		} catch (NumberFormatException e) {
			request.setAttribute("mensaje", "❌ Error: El código de barras debe ser un número válido.");
			request.getRequestDispatcher("index.jsp").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("mensaje", "❌ Ocurrió un error al intentar eliminar el producto.");
			request.getRequestDispatcher("index.jsp").forward(request, response);
		}
	}
}
