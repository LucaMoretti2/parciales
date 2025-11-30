package parciales;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class test {

	
	@BeforeEach
	void setUp() {
		UML diagrama = new UML("UML", new GoogleStrategy());
		Paquete paquete1 = new Paquete("paquete1");
		Variable vi1 = new Variable("vi1");
		Variable vi2 = new Variable("vi2");
		Metodo method1 = new Metodo("method1");
		Metodo method2 = new Metodo("method2");
		Metodo method3 = new Metodo("method3");
		Clase claseA = new Clase("ClaseA", List.of(), List.of(method1));
		Clase claseB = new Clase("ClaseB", List.of(vi1), List.of(method3));
		Clase claseC = new Clase("ClaseC", List.of(vi2), List.of(method2));
		Clase claseD = new Clase("ClaseD", List.of(), List.of());
		Relacion relacion1 = new Relacion("relacion1", claseA, claseC);
		Relacion relacion2 = new Relacion("relacion2", claseC, claseD);
		
		paquete1.agregarClase(claseA);
		paquete1.agregarClase(claseB);
		paquete1.agregarClase(claseC);
		paquete1.agregarRelacion(relacion1);
		paquete1.agregarRelacion(relacion2);
		
	}

	@Test
	void test() {
		fail("Not yet implemented");
	}

}
