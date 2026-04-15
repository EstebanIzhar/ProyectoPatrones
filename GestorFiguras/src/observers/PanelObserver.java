package observers;

import models.Figura;
import processing.core.PApplet;
import java.util.HashMap;
import java.util.Map;

public class PanelObserver implements Observador {
    private PApplet app;
    private Map<Figura, String> ultimaPosicion;
    private int contadorEventos = 0;
    
    public PanelObserver(PApplet app) {
        this.app = app;
        this.ultimaPosicion = new HashMap<>();
    }
    
    @Override
    public void actualizar(Figura figura, String evento, Object datos) {
        contadorEventos++;
        
        if(evento.equals("POSICION_CAMBIO")) {
            ultimaPosicion.put(figura, (String)datos);
        }
        
        if(evento.equals("ESTRATEGIA_CAMBIO")) {
            System.out.println(":: [" + figura.getTipo() + "] Estrategia: " + datos);
        }
    }
    
    public void dibujar() {
        app.fill(0);
        app.textSize(14);
        app.text("=== GESTOR DE FIGURAS ===", 10, 20);
        app.text("Eventos registrados: " + contadorEventos, 10, 40);
        app.text("Figuras activas: " + ultimaPosicion.size(), 10, 60);
        
        int y = 85;
        for(Map.Entry<Figura, String> entry : ultimaPosicion.entrySet()) {
            Figura f = entry.getKey();
            app.text(f.getTipo() + " - Pos: " + entry.getValue(), 15, y);
            y += 18;
        }
    }
}