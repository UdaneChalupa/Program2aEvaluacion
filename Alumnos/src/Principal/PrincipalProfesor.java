package Principal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PrincipalProfesor {

	public static void main(String[] args) {

		HashMap<String,Profesor> ProfesoresH = new HashMap<>();

		Profesor profe=new Profesor(1,"bego");
		Profesor profe1=new Profesor(2, "lorea");
		Profesor profe2=new Profesor(3, null);
		Profesor profe3=new Profesor(4, "si");
		Profesor profe4=null;
		Profesor profe5=new Profesor(3, "si");

		ProfesoresH.put("bego",profe);
		ProfesoresH.put("lorea",profe1);
		ProfesoresH.put("lol",profe2);
		ProfesoresH.put(null,profe3);
		ProfesoresH.put("si",profe4);
		ProfesoresH.put("si",profe5);

		System.out.println(ProfesoresH.isEmpty());
		System.out.println(ProfesoresH.size());

		Iterator<HashMap.Entry<String,Profesor>> itProfesoresH = ProfesoresH.entrySet().iterator();
		while(itProfesoresH.hasNext()) {

			Map.Entry<String,Profesor> nombreProfe = itProfesoresH.next();
			String nombre = nombreProfe.getKey();
			Profesor profesor = nombreProfe.getValue();

			if(profesor != null) {
				profesor.setGrado(profesor.getGrado() + 100); // modificacion grado de profesor
				System.out.println(profesor + "\n");
				// para eliminar
				 itProfesoresH.remove();
				 
			}
		}


}
}
