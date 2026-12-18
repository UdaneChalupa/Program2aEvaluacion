package Principal;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import Clases.Cliente;
import Clases.Entrenamiento;

public class PrincipalHashMap{

	public static void main(String[] args) {
		Cliente cliente1=new Cliente("1234","lukas",LocalDate.parse("2000-01-01"));

		cliente1.añadirEntrenamiento(LocalDate.parse("2005-09-03"), "sentadillas", 8);
		cliente1.añadirEntrenamiento(LocalDate.parse("2005-09-02"), "burpies", 6);
		cliente1.añadirEntrenamiento(LocalDate.parse("2005-09-04"), "jumps", 9);

		System.out.println("CLIENTE POR DEFECTO ");
		cliente1.visualizar();

		cliente1.sumarUnDiaEntrenamientos();

		System.out.println("\n CLIENTE TRAS SUMAR 1 DÍA ");
		cliente1.visualizar();
		System.out.println("\n visualizar hashmap ordenado convirtiednolo a treemap ");

		//como ordenar hashMap
		TreeMap<String,Entrenamiento> entrenamientosT=new TreeMap<String, Entrenamiento>(cliente1.getEntrenamientos());
		System.out.println("viauslizando Treemap ****");
		Iterator<Map.Entry<String,Entrenamiento>>itentrenamientosT=entrenamientosT.entrySet().iterator();

		while(itentrenamientosT.hasNext()) 
		{
			Map.Entry<String,Entrenamiento>codigoEntrenamientos=itentrenamientosT.next();
			String codigo=codigoEntrenamientos.getKey();
			Entrenamiento entrenamientos=codigoEntrenamientos.getValue();

			System.out.println(codigo +" "+entrenamientos+ "\n********");
		}
		//	TreeMap<String, Entrenamiento>entrenamientosTIinverso= new TreeMap<>(Collections.reverseOrder());
	}
}
