package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Producto;

import java.io.IOException;
import java.io.PrintWriter;

import ClasesDAO.ProductoDAO;

/**
 * Servlet implementation class buscarProducto
 */
@WebServlet("/buscarProducto")
public class buscarProducto extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public buscarProducto() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		try (PrintWriter out = response.getWriter()) {
            String codigoParam = request.getParameter("codigo_barras");

            if (codigoParam == null || codigoParam.trim().isEmpty()) {
                out.println("<div class='alert alert-danger text-center'>"
                        + "❌ No se recibió el código de barras."
                        + "</div>");
                return;
            }

            int codigoBarras;
            try {
                codigoBarras = Integer.parseInt(codigoParam);
            } catch (NumberFormatException e) {
                out.println("<div class='alert alert-warning text-center'>"
                        + "⚠ El código de barras debe ser un número válido."
                        + "</div>");
                return;
            }

            ProductoDAO dao = new ProductoDAO();
            Producto producto = dao.buscarProducto(codigoBarras);

            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Resultado de búsqueda</title>");
            out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>");
            out.println("</head>");
            out.println("<body class='bg-light'>");
            out.println("<div class='container py-5'>");

            if (producto != null) {
                out.println("<div class='card shadow p-4 rounded-4'>");
                out.println("<h2 class='text-success text-center'>✅ Producto Encontrado</h2>");
                out.println("<ul class='list-group list-group-flush mt-3'>");
                out.println("<li class='list-group-item'><b>Código de barras:</b> " + producto.getCodigo_barras() + "</li>");
                out.println("<li class='list-group-item'><b>Nombre:</b> " + producto.getNombre_producto() + "</li>");
                out.println("<li class='list-group-item'><b>Marca:</b> " + producto.getMarca() + "</li>");
                out.println("<li class='list-group-item'><b>Precio:</b> $" + producto.getPrecio() + "</li>");
                out.println("</ul>");
                out.println("</div>");
            } else {
                out.println("<div class='alert alert-danger text-center'>"
                        + "❌ No existe un producto con el código ingresado."
                        + "</div>");
            }

            out.println("<div class='text-center mt-4'>");
            out.println("<a href='/Producto.jsp' class='btn btn-outline-primary'>🔙 Volver</a>");
            out.println("</div>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
