package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Usuarios;

import java.io.IOException;

import ClasesDAO.UsuarioDao;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
		//Creamos un objeto para validar la informacion de la operacion dao,
		// hacemos una validacion con el id_rol para dirigir a la pagina correspondiente segun el rol
		
		 String usuario = request.getParameter("usuario");
	        String contrasena = request.getParameter("contrasena");

	        UsuarioDao dao = new UsuarioDao();
	        Usuarios u = dao.login(usuario, contrasena);

	        if (u != null) {
	            HttpSession sesion = request.getSession();
	            sesion.setAttribute("usuario", u);

	            // Redirigir según el rol
	            if (u.getId_rol() == 1) {
	                response.sendRedirect("vista/VistaAdmin.jsp");
	            } else if (u.getId_rol() == 2) {
	                response.sendRedirect("empleado.jsp");
	            }
	        } else {
	        	
	            request.setAttribute("error", "Usuario o contraseña incorrectos");
	            request.getRequestDispatcher("Login.jsp").forward(request, response);
	        }
	    }
	
}

