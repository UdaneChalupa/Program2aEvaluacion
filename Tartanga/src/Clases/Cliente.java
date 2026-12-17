package Clases;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;

public class Cliente extends Persona {

	private HashMap<String,Entrenamiento> entrenamientos;
	private int contador;
	private LocalDate fecha;

	public Cliente(String dNI, String nombre, LocalDate fecha) {
		super(dNI, nombre);
		this.fecha=fecha;
		this.contador=100;
		this.entrenamientos= new HashMap<String,Entrenamiento>();
	}

	public HashMap<String, Entrenamiento> getEntrenamientos() {
		return entrenamientos;
	}

	public void setEntrenamientos(HashMap<String, Entrenamiento> entrenamientos) {
		this.entrenamientos = entrenamientos;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public void añadirEntrenamiento(LocalDate fecha, String nombreEj, int repeticiones) {
		Entrenamiento entrenamiento1= new Entrenamiento(fecha,nombreEj,repeticiones);
		String codigo="WOD-"+ contador;
		contador++;
		entrenamientos.put(codigo,entrenamiento1);
	}

	public void sumarUnDiaEntrenamientos() {
		Iterator<HashMap.Entry<String,Entrenamiento>> itEntrenamiento = entrenamientos.entrySet().iterator();
		while(itEntrenamiento.hasNext()) {
			HashMap.Entry<String,Entrenamiento> parejaClaveValor = itEntrenamiento.next();
			String codigo = parejaClaveValor.getKey();
			Entrenamiento entrenamiento = parejaClaveValor.getValue();
			
			entrenamiento.setFecha(entrenamiento.getFecha().plusDays(1));
		}
	}
	
	@Override
	public void visualizar() {
		System.out.println(this.getDNI() + "  " + this.getNombre() + "  Fecha alta: " + this.fecha);
		Iterator<HashMap.Entry<String,Entrenamiento>>itEntrenamiento=entrenamientos.entrySet().iterator();
		while(itEntrenamiento.hasNext()) {
			HashMap.Entry<String,Entrenamiento>parejaClaveValor=itEntrenamiento.next();
			String codigo=parejaClaveValor.getKey();
			Entrenamiento entrenamiento=parejaClaveValor.getValue();
			
			System.out.println(codigo + " -> " + entrenamiento);
		}
	}
}
