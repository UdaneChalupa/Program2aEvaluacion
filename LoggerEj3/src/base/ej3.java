package base;

import java.util.logging.*;
import java.io.*;

public class ej3 {

	public static void main(String[] args) {
		//crear loggers dentro del main
		Logger LOGGER = Logger.getLogger(ej3.class.getName());
		LOGGER.setLevel(Level.ALL);
		LOGGER.setUseParentHandlers(false);

		//crear el html por defecto
		FileHandler fileHandler = null;
		try {
			new File("logs").mkdirs();
			fileHandler = new FileHandler("logs/Haru.html", true);
			fileHandler.setLevel(Level.ALL);
			fileHandler.setFormatter(new HTMLFormatter());//formato html
			LOGGER.addHandler(fileHandler);
			
			//dice donde has metrido las cosas
			System.out.println("1. Fichero creado en: " + new File("logs/Haru.html").getAbsolutePath());
		} catch (IOException e) {
			//el error si no se creo
			System.err.println("ERROR AL CREAR FICHERO: " + e.getMessage());
			e.printStackTrace();
			return;
		}

		LOGGER.log(Level.INFO, "Iniciando el programa");
		Calculator calc = new Calculator();

		LOGGER.info("Suma de 3 + 4");
		double r1 = calc.add(3, 4);
		LOGGER.info("Resultado suma " + r1);

		LOGGER.info("Resta de 7 - 4");
		double r4 = calc.sub(7, 4);
		LOGGER.info("Resultado Resta " + r4);

		LOGGER.info("Multiplicacion de 5 * 2");
		double r2 = calc.mul(5, 2);
		LOGGER.info("Resultado Multiplicacion " + r2);

		try {
			calc.div(10, 0);
		} catch (ArithmeticException e) {
			LOGGER.severe("Error crítico: división por cero. " + e.getMessage());
		}

		if (fileHandler != null) {
			fileHandler.close();
			System.out.println("2. Fichero cerrado y guardado.");
		}
	}
}
