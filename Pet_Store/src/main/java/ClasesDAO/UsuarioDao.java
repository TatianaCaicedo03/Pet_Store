package ClasesDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import modelo.Conexion;
import modelo.Usuarios;

public class UsuarioDao {
	
	public Usuarios login(String usuario, String contrasena) {
        Usuarios u = null;
        try {
            Connection con = Conexion.conectarMySQL();
            String sql = "SELECT id_usuarios,usuario, Contrasena, id_rol FROM tbl_usuarios  WHERE usuario = ? AND Contrasena = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Usuarios();
                u.setId_usuarios(rs.getInt("id_usuarios"));
                u.setUsuario(rs.getString("usuario"));
                u.setContrasena(rs.getString("Contrasena"));
                u.setId_rol(rs.getInt("id_rol"));
                
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return u;
    }
}
