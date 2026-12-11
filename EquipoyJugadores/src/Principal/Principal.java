package Principal;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {


		// A. CREAR EQUIPOS

		ArrayList<Equipo> equipos = new ArrayList<Equipo>();

		// Crear los 3 equipos
		Equipo equipo1 = new Equipo("Team Falcons", "Overwatch", new ArrayList<Jugador>());
		Equipo equipo2 = new Equipo("Crazy Raccoon", "Overwatch", new ArrayList<Jugador>());
		Equipo equipo3 = new Equipo("HasanTeamUnited", "Program", new ArrayList<Jugador>());

		// Añadir al menos 3 jugadores a cada equipo
		equipo1.agregarJugador(new Jugador("Han Chan", 67, 6767));
		equipo1.agregarJugador(new Jugador("Hanbin", 22, 275));
		equipo1.agregarJugador(new Jugador("Fielder", 22, 260));

		equipo2.agregarJugador(new Jugador("LIP", 23, 300));
		equipo2.agregarJugador(new Jugador("Junbin", 19, 280));
		equipo2.agregarJugador(new Jugador("Shu han", 67, 6767));

		equipo3.agregarJugador(new Jugador("Hadi", 24, 240));
		equipo3.agregarJugador(new Jugador("SparkR", 22, 250));
		equipo3.agregarJugador(new Jugador("Hasan", 67, 6767));

		// Añadir los equipos al ArrayList principal
		equipos.add(equipo1);
		equipos.add(equipo2);
		equipos.add(equipo3);


		// B. LISTAR TODOS LOS EQUIPOS Y SUS JUGADORES

		System.out.println("=== LISTADO DE EQUIPOS Y JUGADORES ===");
		for (int i = 0; i < equipos.size(); i++) {
			Equipo eqActual = equipos.get(i);
			System.out.println("\nEquipo: " + eqActual.getNombreEquipo() + " | Videojuego: " + eqActual.getNombreJuego());

			ArrayList<Jugador> jugadores = eqActual.getJugadores();
			for (int j = 0; j < jugadores.size(); j++) {
				Jugador jugActual = jugadores.get(j);
				System.out.println("   - Nombre: " + jugActual.getNombre() + 
						" | Edad: " + jugActual.getEdad() + 
						" | Puntuación: " + jugActual.getPuntuacion());
			}
		}


		// C. SUMAR PUNTOS

		System.out.println("\n=== SUMAR PUNTOS ===");
		Scanner teclado = new Scanner(System.in);

		System.out.println("Introduce nombre de un equipo:");
		String nombreEq = teclado.nextLine();

		Equipo equipoEncontrado = null;

		// Buscamos el equipo en la lista
		for (Equipo e : equipos) {
			if (e.getNombreEquipo().equalsIgnoreCase(nombreEq)) {
				equipoEncontrado = e;
				break; 
			}
		}

		// Comprobamos si el equipo existe
		if (equipoEncontrado != null) {
			System.out.println("Introduce nombre del jugador:");
			String nombreJug = teclado.nextLine();

			Jugador jugadorEncontrado = null;

			// Buscamos el jugador dentro de la lista de ese equipo
			for (Jugador j : equipoEncontrado.getJugadores()) {
				if (j.getNombre().equalsIgnoreCase(nombreJug)) {
					jugadorEncontrado = j;
					break;
				}
			}

			// Comprobamos si el jugador existe y sumamos puntos
			if (jugadorEncontrado != null) {
				System.out.println("Introduce cantidad de puntos a sumar:");
				while (!teclado.hasNextInt()) {
					System.out.println("Error: Introduce un número entero válido:");
					teclado.next();
				}
				int puntos = teclado.nextInt();
				teclado.nextLine();

				jugadorEncontrado.sumarPuntos(puntos);
				System.out.println("Puntos actualizados correctamente. Nueva puntuación: " + jugadorEncontrado.getPuntuacion());
			} else {
				System.out.println("Error: El jugador no existe en este equipo.");
			}

		} else {
			System.out.println("Error: El equipo no existe.");
		}


		// D. BUSCAR JUGADORES POR EDAD

		System.out.println("\n=== BUSCAR JUGADORES POR EDAD ===");
		System.out.println("Introduce la edad a buscar:");
		while (!teclado.hasNextInt()) {
			System.out.println("Error: Introduce una edad válida (número entero):");
			teclado.next();
		}
		int edadBuscada = teclado.nextInt();
		teclado.nextLine(); 

		boolean encontrado = false;

		System.out.println("Jugadores con " + edadBuscada + " años:");

		// Recorremos cada equipo y cada jugador
		for (Equipo e : equipos) {
			for (Jugador j : e.getJugadores()) {
				if (j.getEdad() == edadBuscada) {
					System.out.println("- " + j.getNombre());
					encontrado = true;
				}
			}
		}

		// Si no hubo coincidencias
		if (!encontrado) {
			System.out.println("No hay ningún jugador con " + edadBuscada + " años.");
		}

		teclado.close();
	}

}
