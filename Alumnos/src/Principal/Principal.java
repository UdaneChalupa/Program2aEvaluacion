package Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;
import Modelo.Alumno;
import Modelo.Ciclo;
public class Principal {


	public static void main(String[] args) {


		ArrayList<Alumno>alumnos= new ArrayList<Alumno>();
		Scanner teclado=new Scanner(System.in);
		alumnos.add(new Alumno("nif1","nombre",null,Ciclo.DAM,true));
		alumnos.add(new Alumno("nif2","nombre",null,Ciclo.DAW,true));
		alumnos.add(new Alumno("nif3","nombre",null,Ciclo.DAM,true));
		alumnos.add(new Alumno("nif4","nombre",null,Ciclo.DAW,true));
		String opcion;


		do {
			System.out.println("que quieres hacer");
			System.out.println("A.Matricular alumno/a/s");
			System.out.println("B.Listado de alumno/a/s ");
			System.out.println("C.Listado de toda la información disponible de un alumno/a ");
			System.out.println("D.Modificar los datos de un alumno. ");
			System.out.println("E.Modificar el  campo repetidor de los alumnos de DAW con una edad determinada ");
			System.out.println("F.Dar de baja a un alumno/a ");
			System.out.println("G.Salir");
			opcion=teclado.nextLine().toUpperCase();
			teclado.nextLine();

			switch(opcion) {
			case "A":

				break;

			case "B":

				break;

			case "C":

				break;

			case "D":

				break;

			case "E":
				modificar(alumnos,teclado);
				break;

			case "F":
				darDeBaja(alumnos,teclado);
				break;

			case "G":
				System.out.println("Saliendo del programa");
				teclado.close();
				break;

			}


		}while(opcion.equals("G"));
	}

	//opcion F
	public static void darDeBaja(ArrayList<Alumno> alumnos, Scanner teclado) {

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}

		System.out.println("Introduce el NIF del alumno: ");
		String nif= teclado.nextLine();
		boolean encontrado=false;

		ListIterator<Alumno> itAlumno = alumnos.listIterator();

		while(itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();

			if (alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado=true;
				itAlumno.remove();
			}
		}
		if (encontrado == false) {
			System.out.println("ERROR: No existe ningun alumno con ese NIF");
		}
		for (Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}

	}//fin de la F


	// opcion E
	public static void modificar(ArrayList<Alumno> alumnos, Scanner teclado) {
		ListIterator<Alumno>i=alumnos.listIterator();
		
		
		System.out.print("Fecha nacimiento (AAAA-MM-DD): ");
		LocalDate fecha = LocalDate.parse(teclado.nextLine());
		System.out.println(fecha.getYear());
		int anio=LocalDate.now().getYear();
		int edad=anio-fecha.getYear();
		System.out.println("tu edad es: "+edad);
		

		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No existe este alumno con estos requisitos");
			return;		
		}

	}//fin E
}
