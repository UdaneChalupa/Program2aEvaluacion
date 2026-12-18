package Clases;

import java.time.LocalDate;

public class Entrenamiento {
 
	private LocalDate fecha;
	private String nombreEj;
	private int repeticiones;
	
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public String getNombreEj() {
		return nombreEj;
	}
	public void setNombreEj(String nombreEj) {
		this.nombreEj = nombreEj;
	}
	public int getRepeticiones() {
		return repeticiones;
	}
	public void setRepeticiones(int repeticiones) {
		this.repeticiones = repeticiones;
	}
	public Entrenamiento(LocalDate fecha, String nombreEj, int repeticiones) {
		this.fecha = fecha;
		this.nombreEj = nombreEj;
		this.repeticiones = repeticiones;
	}

	@Override
	public String toString() {
		return "Fecha: " + fecha + " | Ejercicio: " + nombreEj + " | Repeticiones: " + repeticiones;
	}
	public int getEntrenamiento() {
		// TODO Auto-generated method stub
		return 0;
	}
}
