package Principal;
import java.util.HashMap;
import java.util.Iterator;
import java.time.LocalDate;
import Modelo.Alumno;
import Modelo.Ciclo;
public class PrincipalHashMap {

	public static void main(String[] args) {
		HashMap<String,Alumno> alumnosH = new HashMap<String,Alumno>();
		Alumno alumnoPrimero=new Alumno("nif1","nombre",LocalDate.parse("2000-01-01"),Ciclo.DAM,true);
		Alumno alumnoSegundo=new Alumno("nif2","nombre",LocalDate.parse("2000-11-01"),Ciclo.DAW,false);

		alumnosH.put("nif1",alumnoPrimero);
		alumnosH.put("nif2",alumnoSegundo);

		Iterator<HashMap.Entry<String,Alumno>>itAlumnosH=alumnosH.entrySet().iterator();
		while(itAlumnosH.hasNext()) {
			HashMap.Entry<String,Alumno>parejaClaveValor=itAlumnosH.next();
			String nif=parejaClaveValor.getKey();
			Alumno alumno=parejaClaveValor.getValue();
			System.out.println(alumno);
		}

	}

}
