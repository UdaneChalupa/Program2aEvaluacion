package Proyecto1;

public class ExcursionCultural extends Excursion {
	
	private boolean estudiantes;
	private int DESCUENTO=10;
	
	
	
	public ExcursionCultural(String codigo, Destino destino, int numeroParticipantes, double distanciaRecorrida,
			double duracion, boolean estudiantes) {
		
		//constructor de nuestra clase hereda lo de el archivo que elijas 
		super(codigo, destino, numeroParticipantes, distanciaRecorrida, duracion);
		this.estudiantes = estudiantes;
	}

	public boolean isEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(boolean estudiantes) {
		this.estudiantes = estudiantes;
	}
	
	@Override
	public String toString() {
		return super.toString()+"\nExcursionCultural: estudiantes="+estudiantes;
	}
	@Override//para que el compilador nos ayude
	public double calcularPrecio() {
		if(isEstudiantes())
		return super.calcularPrecio()-super.calcularPrecio()*DESCUENTO/100;
		return super.calcularPrecio();
		
	}
	



}


