package Principal;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import Clases.Cliente;
import Clases.ClienteTreeMap;
import Clases.Entrenamiento;

public class PrincipalTreeMap {

	public static void main(String[] args) {
		ClienteTreeMap cliente1 = new ClienteTreeMap("1234", "lukas", LocalDate.parse("2000-01-01"));

		cliente1.añadirEntrenamiento(LocalDate.parse("2005-09-03"), "sentadillas", 8);
		cliente1.añadirEntrenamiento(LocalDate.parse("2005-09-02"), "burpies", 6);
		cliente1.añadirEntrenamiento(LocalDate.parse("2005-09-04"), "jumps", 9);

		System.out.println("CLIENTE POR DEFECTO ");
		cliente1.visualizar();

		cliente1.sumarUnDiaEntrenamientos();

		System.out.println("\n CLIENTE TRAS SUMAR 1 DÍA ");
		cliente1.visualizar();

		System.out.println("\n AL REVES ");
		Iterator<Map.Entry<String, Entrenamiento>> itEntrenamiento = cliente1.getEntrenamientos().descendingMap().entrySet().iterator();

		while (itEntrenamiento.hasNext()) {
			Map.Entry<String, Entrenamiento> parejaClaveValor = itEntrenamiento.next();
			String codigo = parejaClaveValor.getKey();
			Entrenamiento entrenamiento = parejaClaveValor.getValue();

			System.out.println(codigo + " -> " + entrenamiento);
		}

		// añadir entrenamiento con codigo null
		cliente1.getEntrenamientos().put(null, new Entrenamiento(
				LocalDate.of(2026, 12, 12), "abdominales", 30
				));
		cliente1.visualizar();
		
		
	}
	
}
