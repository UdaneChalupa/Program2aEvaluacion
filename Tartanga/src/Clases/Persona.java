package Clases;
//plantilla cuando pone que no puedes pillar nada de persona
public abstract class Persona {
	
	private String DNI;
	private String nombre;
	
	public String getDNI() {
		return DNI;
	}
	public void setDNI(String dNI) {
		DNI = dNI;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Persona(String dNI, String nombre) {
		DNI = dNI;
		this.nombre = nombre;
	}
	
	public abstract void visualizar();
		
	
	

}
