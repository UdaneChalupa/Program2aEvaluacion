package Clases;

public class Tabajador extends Persona{
	private String usuario;
	private String contraseña;
	private Cargo cargo;
	
	
	public Tabajador(String dNI, String nombre) {
		super(dNI, nombre);

	}

	@Override
	public void visualizar() {
		System.out.println();
	}
	

}
