package parciales;

import java.util.ArrayList;
import java.util.List;

public class Paquete{

	String nombre;
	List<Clase> clases;
	List<Relacion> relaciones;
	List<Paquete> paquetes;
	
	public Paquete(String nombre) {
		this.nombre = nombre;
		this.clases = new ArrayList<>();
	    this.relaciones = new ArrayList<>();
	    this.paquetes = new ArrayList<>();
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public List<Clase> getClases(){
		return clases;
	}
	
	public List<Relacion> getRelaciones(){
		return relaciones;
	}
	
	public List<Paquete> getPaquetes(){
		return paquetes;
	}
	
	public void agregarClase(Clase clase) {
		clases.add(clase);
	}
	
	public void agregarRelacion(Relacion relacion) {
		relaciones.add(relacion);
	}
	
	public void agregarPaquete(Paquete paquete) {
		paquetes.add(paquete);
	}
	
}
