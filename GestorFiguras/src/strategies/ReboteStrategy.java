package strategies;

import models.Figura;

public class ReboteStrategy implements MovimientoStrategy {
    private float dx = 3;
    private float dy = 2;
    
    @Override
    public void mover(Figura figura, int anchoPantalla, int altoPantalla) {
        figura.mover(dx, dy);
        
        if(figura.getX() > anchoPantalla - 30 || figura.getX() < 30) {
            dx *= -1;
        }
        if(figura.getY() > altoPantalla - 80 || figura.getY() < 30) {
            dy *= -1;
        }
    }
    
    @Override
    public String getNombre() {
        return "Rebote️";
    }
}