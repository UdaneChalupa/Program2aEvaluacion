package Clases;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class ClienteTreeMap extends Persona {

	private TreeMap<String,Entrenamiento> entrenamientos;
	private int contador;
	private LocalDate fecha;

	public ClienteTreeMap(String dNI, String nombre, LocalDate fecha) {
		super(dNI, nombre);
		this.fecha=fecha;
		this.contador=100;
		this.entrenamientos= new TreeMap<String,Entrenamiento>();
	}

	public TreeMap<String, Entrenamiento> getEntrenamientos() {
		return entrenamientos;
	}

	public void setEntrenamientos(TreeMap<String, Entrenamiento> entrenamientos) {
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
		Iterator<Map.Entry<String,Entrenamiento>> itEntrenamiento = entrenamientos.entrySet().iterator();
		while(itEntrenamiento.hasNext()) {
			Map.Entry<String,Entrenamiento> parejaClaveValor = itEntrenamiento.next();
			String codigo = parejaClaveValor.getKey();
			Entrenamiento entrenamiento = parejaClaveValor.getValue();
			
			entrenamiento.setFecha(entrenamiento.getFecha().plusDays(1));
		}
	}
	
	@Override
	public void visualizar() {
		System.out.println(this.getDNI() + "  " + this.getNombre() + "  Fecha alta: " + this.fecha);
		Iterator<Map.Entry<String,Entrenamiento>>itEntrenamiento=entrenamientos.entrySet().iterator();
		while(itEntrenamiento.hasNext()) {
			Map.Entry<String,Entrenamiento>parejaClaveValor=itEntrenamiento.next();
			String codigo=parejaClaveValor.getKey();
			Entrenamiento entrenamiento=parejaClaveValor.getValue();
			
			System.out.println(codigo + " -> " + entrenamiento);
		}
	}
}
