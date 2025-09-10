package ClasesDAO;

import ClasesDAO.ProductoDAO;
import modelo.Conexion;
import modelo.Producto;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class ProductoDAO {
	// REGISTRAR PRODUCTO EN LA BASE DE DATOS
	Conexion conector = new Conexion();

	public void registrarProductos(int codigo_barras, String nombre_producto, String marca, String precio) {

		String sql = "Insert into tbl_productos (codigo_barras,nombre_producto,marca,precio)VALUES (?,?,?,?)";

		Connection dbConnection = null;
		PreparedStatement pst = null;

		try {
// llenamos los datos  y los insertamos en la base de datos, para registar un producto
			dbConnection = conector.conectarMySQL();
			pst = dbConnection.prepareStatement(sql);
			pst.setInt(1, codigo_barras);
			pst.setString(2, nombre_producto);
			pst.setString(3, marca);
			pst.setString(4, precio);

			pst.executeUpdate();
			JOptionPane.showConfirmDialog(null, "Registro con exito");
		} catch (SQLException e) {
			System.out.println(e.getMessage());

		}
	}

	// Eliminar producto
//En esta funcion  eliminamos un producto por pk desde la aplicacion web, en el que  miramos la consulta en base de datos 
	//y eliminamos si existe en otro caso, se envia un mensaje si no xiste, o un Exception si hay un error diferente.
	public boolean eliminar(int codigo_barras) {
		String sql = "DELETE FROM tbl_productos WHERE codigo_barras = ?";
		boolean eliminado = false;

		try (Connection conn = Conexion.conectarMySQL()) {
			if (conn == null) {
				System.err.println("❌ Conexión nula al intentar eliminar producto.");
				return false;
			}

			try (PreparedStatement ps = conn.prepareStatement(sql)) {
				ps.setInt(1, codigo_barras);
				int filasAfectadas = ps.executeUpdate();

				if (filasAfectadas > 0) {
					eliminado = true;
					System.out.println(" Producto eliminado con código: " + codigo_barras);
				} else {
					System.out.println(" No existe producto con el código: " + codigo_barras);
				}
			}
		} catch (SQLException e) {
			System.err.println(" Error al eliminar producto: " + e.getMessage());
		}

		return eliminado;
	}
//Buscar
	//En esta funcion  Buscamos un producto con el codigo de barras, consultamos la base de datos y si existe entonces, nos muestra los datos del producto.
	//en caso de que haya un error en la consulta manda un Exeption
	 public Producto buscarProducto(int  codigo_barras) {
	        Producto prod = null;
	        String sql = "SELECT * FROM tbl_productos WHERE codigo_barras = ?";
	        try (Connection con = Conexion.conectarMySQL();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1,  codigo_barras);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                prod = new Producto();
	                prod.setCodigo_barras(rs.getInt("codigo_barras"));
	                prod.setNombre_producto(rs.getString("nombre_producto"));
	                prod.setMarca(rs.getString("marca"));
	                prod.setPrecio(rs.getString("precio"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return prod;
	    }
	 
	//ACTUALIZAR
	 //En esta  funcion se actualiza el producto con el codigo de barras, en el que se debe escribir el codigo y datos del producto a actualizar, pero hay que llenar todos los datos. 
	 //se actualizan los datos del producto en la base de datos. 
	 public boolean actualizar(Producto p) {
		    boolean actualizado = false;
		    try (Connection con = Conexion.conectarMySQL()) {
		        String sql = "UPDATE tbl_productos SET nombre_producto=?, marca=?, precio=? WHERE codigo_barras=?";
		        PreparedStatement ps = con.prepareStatement(sql);
		        ps.setString(1, p.getNombre_producto());
		        ps.setString(2, p.getMarca());
		        ps.setString(3, p.getPrecio());
		        ps.setInt(4, p.getCodigo_barras());

		        int rows = ps.executeUpdate();
		        if (rows > 0) {
		            actualizado = true;
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return actualizado;
		}


	
}
