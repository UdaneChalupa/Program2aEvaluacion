package Principal;

import java.time.LocalDate;
import Clases.Cliente;

public class Principal{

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
		
	}
}
