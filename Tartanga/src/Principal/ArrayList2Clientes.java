package Principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import Clases.Cliente;
public class ArrayList2Clientes {

	public static void main(String[] args) {
		ArrayList<Cliente> cliente = new ArrayList<Cliente>();
		
		// Añadir objetos Cliente (DNI, nombre, fecha)
				cliente.add(new Cliente("111A", "lukas", LocalDate.parse("2000-01-01")));
				cliente.add(new Cliente("222B", "maria", LocalDate.parse("2001-05-10")));
				cliente.add(new Cliente("333C", "ander", LocalDate.parse("1999-08-20")));
		
		//este int es la posicion
		int  PosicionMeCagoEnTodo=1;
		
		//añadir cliente nuevo
		cliente.add(new Cliente("222E", "Jorge",LocalDate.parse("2000-01-01")));
		
		//sergio es el elemento
		String MeCagoEnTodo2="Sergio";
	
		//insertar los elementos en la posicion 
		cliente.add(PosicionMeCagoEnTodo,MeCagoEnTodo2);
		
		int longitud= cliente.size();
		boolean vacio =cliente.isEmpty();
		
		System.out.println((0));
		System.out.println((1));
		System.out.println((2));
		System.out.println((3));
		
		//recorrer el array
		for(int i=0;i<cliente.size();i++) {
			System.out.println(cliente.get(i));
		}
		//ordenar la lista de clientes
		Collections.sort(cliente);

		
		
		//borrar la el primer elemento que encuentra
		cliente.remove(MeCagoEnTodo2);
		//borrar el elemento(pobre sergio)
		cliente.remove(PosicionMeCagoEnTodo);
		
	}

}
//arrayList añadiendo clientes borrandolos añadiendo y modificando 
