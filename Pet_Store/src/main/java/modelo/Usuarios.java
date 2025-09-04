package modelo;

public class Usuarios {
public int id_usuarios;
public String usuario;
public String Contrasena;
public int id_rol;
public int getId_usuarios() {
	return id_usuarios;
	
}
public void setId_usuarios(int id_usuarios) {
	this.id_usuarios = id_usuarios;
}
public String getUsuario() {
	return usuario;
}
public void setUsuario(String usuario) {
	this.usuario = usuario;
}
public String getContrasena() {
	return Contrasena;
}
public void setContrasena(String contrasena) {
	Contrasena = contrasena;
}
public int getId_rol() {
	return id_rol;
}
public void setId_rol(int id_rol) {
	this.id_rol = id_rol;
}
public Usuarios(int id_usuarios, String usuario, String contrasena, int id_rol) {
	super();
	this.id_usuarios = id_usuarios;
	this.usuario = usuario;
	Contrasena = contrasena;
	this.id_rol = id_rol;
}
public Usuarios() {
	// TODO Auto-generated constructor stub
}
public void setNombreRol(String string) {
	// TODO Auto-generated method stub
	
}

}
