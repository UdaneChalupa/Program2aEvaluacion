package base;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;


public class HTMLFormatter extends Formatter {


    
    public String format(LogRecord record) {
        StringBuilder sb = new StringBuilder();
        
        String colorFila = "";
        if (record.getLevel().intValue() >= Level.SEVERE.intValue()) {
            colorFila = " style=\"background-color: #ffcccc;\"";
        } else if (record.getLevel().intValue() >= Level.WARNING.intValue()) {
            colorFila = " style=\"background-color: #fff3cd;\"";
        }


        sb.append("<tr").append(colorFila).append(">\n");
        
        sb.append("\t<td><b>").append(record.getLevel()).append("</b></td>\n");
        
        sb.append("\t<td>").append(calcularFecha(record.getMillis())).append("</td>\n");
        
        sb.append("\t<td>").append(record.getSourceClassName()).append("</td>\n");
        
        sb.append("\t<td>").append(formatMessage(record)).append("</td>\n");
        
        sb.append("</tr>\n");
        
        return sb.toString();
    }


    
    public String getHead(Handler h) {
        return "<!DOCTYPE html>\n" +
               "<html lang=\"es\">\n" +
               "<head>\n" +
               "<meta charset=\"UTF-8\">\n" +
               "<title>Registro de Logs</title>\n" +
               "<style>\n" +
               "  body { font-family: Arial, sans-serif; margin: 20px; }\n" +
               "  table { width: 100%; border-collapse: collapse; }\n" +
               "  th, td { border: 1px solid #dddddd; padding: 8px; text-align: left; }\n" +
               "  th { background-color: #2c3e50; color: white; }\n" +
               "</style>\n" +
               "</head>\n" +
               "<body>\n" +
               "<h2>Logs de la Aplicación</h2>\n" +
               "<table>\n" +
               "<tr>\n" +
               "\t<th>Nivel</th>\n" +
               "\t<th>Fecha y Hora</th>\n" +
               "\t<th>Clase</th>\n" +
               "\t<th>Mensaje</th>\n" +
               "</tr>\n";
    }


    // Se ejecuta al cerrar el archivo de log (cierra la tabla y el HTML)
    
    public String getTail(Handler h) {
        return "</table>\n</body>\n</html>";
    }


    private String calcularFecha(long millisecs) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Date resultDate = new Date(millisecs);
        return dateFormat.format(resultDate);
    }
}