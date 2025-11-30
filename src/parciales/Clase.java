package parciales;

import java.util.List;

public class Clase {

	String nombre;
	List<Variable> variables;
	List<Metodo> metodos;
	
	public Clase(String nombre, List<Variable> variables, List<Metodo> metodos) {
		this.nombre = nombre;
		this.variables  = (List<Variable>) variables;
		this.metodos  = (List<Metodo>) metodos;
	}
	
	public boolean tieneSuperclase() {
		return true;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public List<Variable> getVariables(){
		return variables;
	}
	
	public List<Metodo> getMetodos(){
		return metodos;
	}
	
	public void agregarVariable(Variable var) {
		variables.add(var);
	}
	
	public void agregarMetodo(Metodo meth) {
		metodos.add(meth);
	}
}
