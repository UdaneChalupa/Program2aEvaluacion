package Main;

import java.util.ArrayList;

import Modelo.Campesino;
import Modelo.Mago;
import Modelo.Personaje;
import Modelo.Soldado;
import Modelo.Tipo;

public class Main {

	public static void main(String[] args) {
		Personaje[] personajes = new Personaje[3];
		rellenarArray(personajes);
		recorrerArrayMostrandoCampesino(personajes);
	}

	public static void rellenarArray(Personaje[] personajes) {
		personajes[0] = new Mago("Udane", 5, 55, 10, Tipo.FUEGO);
		personajes[1] = new Soldado("Udane", 5, 55, "lanza", 35);
		personajes[2] = new Campesino("Udane", 5, 55, "hoz", 20);
	}

	public static void recorrerArrayMostrandoCampesino(Personaje[] personajes) {

		for (int i = 0; i < personajes.length; i++) {
			if (personajes[i] != null && personajes[i] instanceof Campesino) {
				personajes[i].presentarse();
			}
		}
		System.out.println("Numero de personajes creados: " + Personaje.getNumeroPersonajes());
		System.out.println("\n");
		System.out.println("*************************");		
		
		//  crear y rellenar el ArrayList
		ArrayList<Personaje> personajeAL = new ArrayList<Personaje>();
		for (int contador = 0; contador < 4; contador++) {
			personajeAL.add(new Campesino("campesino" + contador, 5, 55, "hoz", 20));
		}

		// 2.eliminar el elemento en la posición 1
		personajeAL.remove(1);

		// 3. mostrar
		for (int contador = 0; contador < personajeAL.size(); contador++) {
			if (personajeAL.get(contador) != null)
				personajeAL.get(contador).presentarse();
			else
				System.out.println("Es null");
		}
	}
}
