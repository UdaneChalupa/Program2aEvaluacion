package base;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class main {

	public static void main(String[] args) {

		// Creamos la instancia del Logger asociada a esta clase
		Logger logger = Logger.getLogger(main.class.getName());
		// Desactivamos los handlers por defecto para que los logs no salgan por consola
		logger.setUseParentHandlers(false);
		// Establecemos el nivel mínimo de registro del Logger en INFO
		logger.setLevel(Level.INFO);

		// Declaramos el FileHandler fuera del try para poder cerrarlo después en el finally
		FileHandler fileHandler = null;

		try {
			// Comprobamos y creamos la carpeta 'logs' en la raíz del proyecto si no existe
			new File("logs").mkdirs();

			// Creamos el FileHandler apuntando al archivo (true = añade al final sin borrar lo anterior)
			fileHandler = new FileHandler("logs/calculadora.log", true);
			// Asignamos el formato de texto plano estándar (SimpleFormatter)
			fileHandler.setFormatter(new SimpleFormatter());
			// Establecemos que el fichero registre mensajes a partir del nivel INFO
			fileHandler.setLevel(Level.INFO);

			// Vinculamos el FileHandler configurado a nuestro Logger
			logger.addHandler(fileHandler);

		} catch (IOException e) {
			// Si ocurre un fallo de entrada/salida al crear el archivo, mostramos el error y salimos
			System.err.println("Error al crear el fichero de log: " + e.getMessage());
			return;
		}

		// Creamos el objeto de la clase Calculator para realizar las operaciones
		Calculator calc = new Calculator();

		// Registramos un mensaje INFO antes y después de realizar la suma
		logger.info("Operación a realizar: Suma de 10 + 5");
		double resSuma = calc.add(10, 5);
		logger.info("Resultado obtenido de la suma: " + resSuma);

		// Registramos un mensaje INFO antes y después de realizar la resta
		logger.info("Operación a realizar: Resta de 10 - 5");
		double resResta = calc.sub(10, 5);
		logger.info("Resultado obtenido de la resta: " + resResta);

		// Registramos un mensaje INFO antes y después de realizar la multiplicación
		logger.info("Operación a realizar: Multiplicación de 10 * 5");
		double resMul = calc.mul(10, 5);
		logger.info("Resultado obtenido de la multiplicación: " + resMul);

		// Envolvemos la división en un bloque try-catch para controlar la división por cero
		try {
			logger.info("Operación a realizar: División de 10 / 0");
			double resDiv = calc.div(10, 0);
			logger.info("Resultado obtenido de la división: " + resDiv);
		} catch (ArithmeticException e) {
			// Si se lanza la excepción aritmética, registramos un error crítico de nivel SEVERE
			logger.severe("Error crítico en la división: " + e.getMessage());
		} finally {
			// Nos aseguramos de cerrar el FileHandler para liberar el archivo (.lck) y guardar los datos
			if (fileHandler != null) {
				fileHandler.close();
			}
		}
	}
}
