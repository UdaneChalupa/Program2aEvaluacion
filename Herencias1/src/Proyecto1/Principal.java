package Proyecto1;

public class Principal {

	public static void main(String[] args) {
		
		/*ExcursionCultural ExcursionCulturalEstudiantes = new ExcursionCultural("1", Destino.CIUDAD, 25, 150, 10,true);
		System.out.println(ExcursionCulturalEstudiantes.toString());
		System.out.println(ExcursionCulturalEstudiantes.calcularPrecio());
		
		ExcursionCultural=excurCultural=new ExcursionCultural("2", Destino.CIUDAD, 25, 150, 10,false);
		
		System.out.println(excurCultural.toString());
		System.out.println(excurCultural.calcularPrecio));
		*/
		
		ExcursionBuceo excursionBuceoConEquipo=new ExcursionBuceo("2", Destino.PLAYA,10,100,
			1, false, 6, true);
		System.out.println(excursionBuceoConEquipo.toString());
		
		/*ExcursionBuceo excurBuceoSinCertiYsinEquipo=new ExcursionBuceo("2", Destino.PLAYA,10,100,
				1, false, 6, false);
		System.out.println(excurBuceoSinCertiYsinEquipo.toString());
		*/
	}

}
