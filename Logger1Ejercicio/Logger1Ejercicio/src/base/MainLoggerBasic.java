
package base;

import java.util.logging.*;

public class MainLoggerBasic {

    public static void main(String[] args) {

        // Crear logger
        Logger logger = Logger.getLogger(MainLoggerBasic.class.getName());

        // Evitar duplicados con el logger raíz
        logger.setUseParentHandlers(false);

        // Crear console handler
        Handler handler = new ConsoleHandler();
        logger.addHandler(handler);

        // Definir nivel
        handler.setLevel(Level.INFO);
        logger.setLevel(Level.INFO);

        logger.info("Iniciando el programa");

        Calculator calc = new Calculator();

        // Suma
        logger.info("Suma de 3 + 4");
        double r1 = calc.add(3, 4);
        logger.info("Resultado de suma: " + r1);

        // Resta
        logger.info("Resta de 7 - 4");
        double r4 = calc.sub(7, 4);
        logger.info("Resultado de resta: " + r4);

        // Multiplicación
        logger.info("Multiplicación de 5 * 2");
        double r2 = calc.mul(5, 2);
        logger.info("Resultado de multiplicación: " + r2);

        // División
        logger.info("División de 10 / 0");

        try {
            calc.div(10, 0);
        } catch (ArithmeticException e) {
            logger.severe("Error de división: " + e.getMessage());
        }

        logger.info("Fin del programa");
    }
}
