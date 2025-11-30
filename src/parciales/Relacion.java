package parciales;

public class Relacion {

	String nombre;
	Clase claseDestino;
	Clase claseOrigen;
	
	public Relacion(String nombre, Clase claseDestino, Clase claseOrigen) {
		this.nombre = nombre;
		this.claseDestino = claseDestino;
		this.claseOrigen = claseOrigen;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public Clase getClaseDestino() {
		return claseDestino;
	}
	
	public Clase getClaseOrigen() {
		return claseOrigen;
	}
	

}
