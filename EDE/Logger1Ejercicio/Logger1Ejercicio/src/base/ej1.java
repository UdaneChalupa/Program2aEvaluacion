package base;


import java.io.IOException;
import java.util.logging.*;


public class ej1 {


	public static void main(String[] args) {
		// 1.- Crear instancia logger
		Logger logger = Logger.getLogger(ej1.class.getName());
		// 2.- Evitar duplicado con el logger raiz.
		logger.setUseParentHandlers(false);;
		// 3.- Crear consoleHndler
		FileHandler fileHandler = null;
		try {
			fileHandler = new FileHandler("logs/calculadora.log", true);
			fileHandler.setLevel(Level.ALL);
			fileHandler.setFormatter(new SimpleFormatter());
			logger.addHandler(fileHandler);
		} catch (IOException e) {
			System.err.println("No se pudo crear el fichero de log: " + e.getMessage());
			return;
		}
		//4.- Definir nivel
		logger.setLevel(Level.INFO);
		
		logger.info("Iniciando el programa");
		Calculator calc = new Calculator();
		logger.info("Suma de 3 + 4");
		double r1 = calc.add(3, 4);
		logger.info("Resultado suma " + r1);
		
		logger.info("Suma de 7 - 4");
		double r4 = calc.sub(7, 4);
		logger.info("Resultado resta " + r4);
		
		logger.info("Suma de 5 * 2");
		double r2 = calc.mul(5, 2);
		logger.info("Resultado por " + r2);
		
		try {
			calc.div(10, 0);
			
		} catch(ArithmeticException e) {
			logger.severe("Error de division" + e.getMessage());
		}
		logger.info("Programa finalizado");
	}
}