
package Principal;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;

import Modelo.Alumno;
import Modelo.Ciclo;

public class Principal {


	public static void main(String[] args) {


		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		Scanner teclado = new Scanner(System.in);

		String opcion;


		do {

			System.out.println("que quieres hacer");
			System.out.println("A.Matricular alumno/a/s");
			System.out.println("B.Listado de alumno/a/s");
			System.out.println("C.Listado de toda la información disponible de un alumno/a");
			System.out.println("D.Modificar los datos de un alumno.");
			System.out.println("E.Modificar el campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("F.Dar de baja a un alumno/a");
			System.out.println("G.Salir");

			opcion = teclado.nextLine().toUpperCase();


			switch(opcion) {

			case "A":
				matricular(alumnos, teclado);
				break;

			case "B":
				listado(alumnos);
				break;

			case "C":
				listadoUnAlumno(alumnos, teclado);
				break;

			case "D":
				modificarDatos(alumnos, teclado);
				break;

			case "E":
				modificar(alumnos, teclado);
				break;

			case "F":
				darDeBaja(alumnos, teclado);
				break;

			case "G":
				System.out.println("Saliendo del programa");
				break;

			default:
				System.out.println("ERROR: Opción incorrecta");
				break;
			}


		}while(!opcion.equals("G"));

		teclado.close();
	}


	// OPCION A

	public static void matricular(ArrayList<Alumno> alumnos, Scanner teclado) {

		String respuesta;

		do {

			System.out.println("Introduce el NIF del alumno: ");
			String nif = teclado.nextLine();

			Alumno alumnoExistente = null;
			int matriculas = 0;

			for (Alumno alumno : alumnos) {

				if (alumno.getNif().equalsIgnoreCase(nif)) {
					alumnoExistente = alumno;
					matriculas++;
				}
			}

			if (matriculas == 2) {

				System.out.println("Alumno/a ya introducido");

			} else if (matriculas == 1) {

				Ciclo otroCiclo;

				if (alumnoExistente.getCiclo() == Ciclo.DAM) {
					otroCiclo = Ciclo.DAW;
				} else {
					otroCiclo = Ciclo.DAM;
				}

				System.out.println("El alumno ya está matriculado en "
						+ alumnoExistente.getCiclo());

				System.out.println("Se matriculará en " + otroCiclo);

				System.out.println("¿Es repetidor/a? (s/n)");
				respuesta = teclado.nextLine();

				boolean repetidor = respuesta.equalsIgnoreCase("s");

				alumnos.add(new Alumno(alumnoExistente.getNif(),
						alumnoExistente.getNombre(),
						alumnoExistente.getFecha(),
						otroCiclo, repetidor));

				System.out.println("Matrícula realizada");

			} else {

				System.out.println("Nombre: ");
				String nombre = teclado.nextLine();

				System.out.println("Fecha nacimiento (AAAA-MM-DD): ");
				LocalDate fecha = LocalDate.parse(teclado.nextLine());//parse es traducir tipo de dato

				System.out.println("Ciclo (DAM/DAW): ");
				Ciclo ciclo = Ciclo.valueOf(teclado.nextLine().toUpperCase());

				System.out.println("¿Es repetidor/a? (s/n)");
				respuesta = teclado.nextLine();

				boolean repetidor = respuesta.equalsIgnoreCase("s");

				alumnos.add(new Alumno(nif, nombre, fecha, ciclo, repetidor));

				System.out.println("Matrícula realizada");
			}

			System.out.println("¿Quieres matricular otro alumno/a? (s/n)");
			respuesta = teclado.nextLine();

		}while(respuesta.equalsIgnoreCase("s"));

	}//fin A


	// OPCION B

	public static void listado(ArrayList<Alumno> alumnos) {

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}

		for (Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}

	}//fin B


	// OPCION C

	public static void listadoUnAlumno(ArrayList<Alumno> alumnos, Scanner teclado) {

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}

		System.out.println("Introduce el NIF del alumno: ");
		String nif = teclado.nextLine();

		boolean encontrado = false;

		for (Alumno alumno : alumnos) {

			if (alumno.getNif().equalsIgnoreCase(nif)) {

				System.out.println(alumno.toString());
				encontrado = true;
			}
		}

		if (encontrado == false) {
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
		}

	}//fin C


	// OPCION D

	public static void modificarDatos(ArrayList<Alumno> alumnos, Scanner teclado) {

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}

		System.out.println("Introduce el NIF del alumno: ");
		String nif = teclado.nextLine();

		boolean encontrado = false;

		String nombre = null;
		LocalDate fecha = null;

		for (Alumno alumno : alumnos) {

			if (alumno.getNif().equalsIgnoreCase(nif)) {

				if (encontrado == false) {

					System.out.println("Nuevo nombre: ");
					nombre = teclado.nextLine();

					System.out.println("Nueva fecha nacimiento (AAAA-MM-DD): ");
					fecha = LocalDate.parse(teclado.nextLine());

					encontrado = true;
				}

				alumno.setNombre(nombre);
				alumno.setFecha(fecha);

				System.out.println("¿Es repetidor/a en "+ alumno.getCiclo() + "? (s/n)");

				String respuesta = teclado.nextLine();

				alumno.setRepetidor(respuesta.equalsIgnoreCase("s"));
			}
		}

		if (encontrado == false) {
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
		} else {
			System.out.println("Datos modificados");
		}

	}//fin D


	// OPCION E

	public static void modificar(ArrayList<Alumno> alumnos, Scanner teclado) {

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}

		System.out.println("Introduce la edad: ");
		int edad = Integer.parseInt(teclado.nextLine());

		boolean encontrado = false;

		for (Alumno alumno : alumnos) {

			if (alumno.getCiclo() == Ciclo.DAW && alumno.getFecha() != null) {

				Period periodo = Period.between(alumno.getFecha(), LocalDate.now());

				int edadAlumno = periodo.getYears();

				if (edadAlumno == edad) {

					String repe = (alumno.isRepetidor())
							? " es repetidor"
									: " no es repetidor";

					System.out.println("El alumno "
							+ alumno.getNombre() + repe);

					System.out.println("¿Quieres cambiar el repetidor? (s/n)");
					String respuesta = teclado.nextLine();

					if (respuesta.equalsIgnoreCase("s")) {
						alumno.setRepetidor(!alumno.isRepetidor());
					}

					encontrado = true;
				}
			}
		}

		if (encontrado == false) {
			System.out.println("ERROR: No existen alumnos de DAW con esa edad");
		}

	}//fin E


	// OPCION F

	public static void darDeBaja(ArrayList<Alumno> alumnos, Scanner teclado) {

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}

		System.out.println("Introduce el NIF del alumno: ");
		String nif = teclado.nextLine();

		boolean encontrado = false;

		for (Alumno alumno : alumnos) {

			if (alumno.getNif().equalsIgnoreCase(nif)) {

				System.out.println(alumno.toString());
				encontrado = true;
			}
		}

		if (encontrado == false) {
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
			return;
		}

		System.out.println("¿Seguro que quieres dar de baja al alumno/a? (s/n)");
		String respuesta = teclado.nextLine();

		if (respuesta.equalsIgnoreCase("s")) {

			ListIterator<Alumno> itAlumno = alumnos.listIterator();

			while (itAlumno.hasNext()) {

				Alumno alumno = itAlumno.next();

				if (alumno.getNif().equalsIgnoreCase(nif)) {
					itAlumno.remove();
				}
			}

			System.out.println("Alumno/a dado de baja");

		} else {
			System.out.println("Baja cancelada");
		}

	}//fin F

}
