package parciales;

import java.util.ArrayList;
import java.util.List;

public class UML {
	
	List<Clase> clases;
	List<Relacion> relaciones;
	List<Paquete> paquetes;
	String nombre;
	AlmacenamientoStrategy estrategiaDeGuardado;
	
	public UML(String nombre, AlmacenamientoStrategy estrategiaDeGuardado) {
		this.nombre = nombre;
		this.clases = new ArrayList<>();
		this.relaciones = new ArrayList<>();
		this.paquetes = new ArrayList<>();
		setStrategy(estrategiaDeGuardado);		
	}
	
	public int cantidadDeClases() {
		
		return clases.size();		
				
	}
	
	public Paquete paqueteMasGrande() {
		
		Paquete paqueteMasGrandeHastaAhora = paquetes.getFirst();
		int contador = paqueteMasGrandeHastaAhora.clases.size();
		for(Paquete p: paquetes) {
			if(p.clases.size() >= paqueteMasGrandeHastaAhora.clases.size()) {
				contador = p.clases.size();
			}
		}
		return paqueteMasGrandeHastaAhora;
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
	
	public void setStrategy(AlmacenamientoStrategy strategy) {
		estrategiaDeGuardado = strategy;
	}
	
	public void guardar(String unaRuta, String unContenido) {
		estrategiaDeGuardado.guardar(String unaRuta, String unContenido);
	}
}
