package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class ej4 {

	public static void main(String[] args) {

		try {

			//  Carga del archivo de propiedades externo
			LogManager.getLogManager().readConfiguration(new FileInputStream("config/logging.properties"));
		} catch (IOException e) {
			System.err.println("Error al cargar el fichero de configuración: " + e.getMessage());
			return;
		}

		// Creación del Logger DESPUÉS de cargar el archivo de propiedades
		Logger logger = Logger.getLogger(ej4.class.getName());

		// Instancia de la calculadora
		Calculator calc = new Calculator();

		// Registrar mensajes antes y después de llamar a los métodos
		logger.info("Operación a realizar: Suma de 10 + 5");
		double resSuma = calc.add(10, 5);
		logger.info("Resultado obtenido de la suma: " + resSuma);

		logger.info("Operación a realizar: Resta de 10 - 5");
		double resResta = calc.sub(10, 5);
		logger.info("Resultado obtenido de la resta: " + resResta);

		logger.info("Operación a realizar: Multiplicación de 10 * 5");
		double resMul = calc.mul(10, 5);
		logger.info("Resultado obtenido de la multiplicación: " + resMul);

		//  Manejar la excepción de división por cero
		try {
			logger.info("Operación a realizar: División de 10 / 0");
			double resDiv = calc.div(10, 0);
			logger.info("Resultado obtenido de la división: " + resDiv);
		} catch (ArithmeticException e) {
			logger.severe("Error crítico en la división: " + e.getMessage());
		}
	}
}
