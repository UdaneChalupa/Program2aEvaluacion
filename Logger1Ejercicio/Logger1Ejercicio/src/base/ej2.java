
package base;

import java.util.logging.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ej2 {

    public static void main(String[] args) {

        // Crear la carpeta logs si no existe
        try {
            Files.createDirectories(Paths.get("logs"));
        } catch (Exception e) {
            System.out.println("Error al crear la carpeta logs");
            return;
        }

        // Crear logger
        Logger logger = Logger.getLogger(ej2.class.getName());

        // Evitar duplicados con el logger raíz
        logger.setUseParentHandlers(false);

        try {

            // Crear FileHandler
            FileHandler handler =
                    new FileHandler("logs/calculadora.log", true);

            // Asignar SimpleFormatter
            handler.setFormatter(new SimpleFormatter());

            // Establecer nivel INFO
            handler.setLevel(Level.INFO);
            logger.setLevel(Level.INFO);

            // Añadir handler al logger
            logger.addHandler(handler);

            logger.info("Iniciando el programa");

            Calculator calc = new Calculator();

            // SUMA
            logger.info("Suma de 3 + 4");
            double r1 = calc.add(3, 4);
            logger.info("Resultado de suma: " + r1);

            // RESTA
            logger.info("Resta de 7 - 4");
            double r2 = calc.sub(7, 4);
            logger.info("Resultado de resta: " + r2);

            // MULTIPLICACION
            logger.info("Multiplicacion de 5 * 2");
            double r3 = calc.mul(5, 2);
            logger.info("Resultado de multiplicacion: " + r3);

            // DIVISION
            logger.info("Division de 10 / 0");

            try {
                double r4 = calc.div(10, 0);
                logger.info("Resultado de division: " + r4);

            } catch (ArithmeticException e) {
                logger.severe("Error de division: " + e.getMessage());
            }

            logger.info("Fin del programa");

            // Cerrar el handler
            handler.close();

        } catch (IOException e) {
            System.out.println("Error al configurar el logging: "
                    + e.getMessage());
        }
    }
}
