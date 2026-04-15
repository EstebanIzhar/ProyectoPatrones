package observers;

import models.Figura;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class LoggerObserver implements Observador {
    private PrintWriter writer;
    
    public LoggerObserver() {
        try {
            writer = new PrintWriter(new FileWriter("figuras_log.txt", true));
            writer.println("=== INICIO DE SESIÓN: " + LocalDateTime.now() + " ===");
            writer.flush();
        } catch(Exception e) {
            System.out.println("No se pudo crear archivo de log");
        }
    }
    
    @Override
    public void actualizar(Figura figura, String evento, Object datos) {
        if(writer != null) {
            writer.println(LocalDateTime.now() + " | " + 
                          figura.getTipo() + " | " + 
                          evento + " | " + datos);
            writer.flush();
        }
    }
}