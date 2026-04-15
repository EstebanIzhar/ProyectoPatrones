package commands;

import models.Figura;

public class MoverCommand implements Comando {
    private Figura figura;
    private float dx, dy;
    private float xAnterior, yAnterior;
    
    public MoverCommand(Figura figura, float dx, float dy) {
        this.figura = figura;
        this.dx = dx;
        this.dy = dy;
    }
    
    @Override
    public void ejecutar() {
        xAnterior = figura.getX();
        yAnterior = figura.getY();
        figura.mover(dx, dy);
    }
    
    @Override
    public void deshacer() {
        figura.setPosicion(xAnterior, yAnterior);
        figura.mover(0, 0); // Forzar notificación
    }
    
    @Override
    public String getNombre() {
        return "Mover " + figura.getTipo() + " (" + dx + "," + dy + ")";
    }
}