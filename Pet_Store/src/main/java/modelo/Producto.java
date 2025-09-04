package modelo;

public class Producto {

	public int codigo_barras;
	public String nombre_producto;
	public String marca;
	public String precio;

	public Producto(int codigo_barras, String nombre_producto, String marca, String precio) {
		super();
		this.codigo_barras = codigo_barras;
		this.nombre_producto = nombre_producto;
		this.marca = marca;
		this.precio = precio;
	}

	public Producto() {
		// TODO Auto-generated constructor stub
	}

	public int getCodigo_barras() {
		return codigo_barras;
	}

	public void setCodigo_barras(int codigo_barras) {
		this.codigo_barras = codigo_barras;
	}

	public String getNombre_producto() {
		return nombre_producto;
	}

	public void setNombre_producto(String nombre_producto) {
		this.nombre_producto = nombre_producto;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getPrecio() {
		return precio;
	}

	public void setPrecio(String precio) {
		this.precio = precio;
	}

}
