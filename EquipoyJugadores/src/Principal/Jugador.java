package Principal;

public class Jugador {
	private	String Nombre ;
	private	int edad;
	private	int puntuacion;
	public Jugador(String nombre, int edad, int puntuacion) {
		super();
		Nombre = nombre;
		this.edad = edad;
		this.puntuacion = puntuacion;
	}
	public String getNombre() {
		return Nombre;
	}
	public void setNombre(String nombre) {
		Nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getPuntuacion() {
		return puntuacion;
	}
	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}
	public int sumarPuntos(int puntos) {

		this.puntuacion+= puntos;

		return 	this.puntuacion;



	}
	@Override
	public String toString() {
		return "Jugador [Nombre=" + Nombre + ", edad=" + edad + ", puntuacion=" + puntuacion + "]";
	}

}
