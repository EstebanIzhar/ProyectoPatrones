package strategies;

import models.Figura;

public class LinealStrategy implements MovimientoStrategy {
    private float velocidadX = 2;
    
    @Override
    public void mover(Figura figura, int anchoPantalla, int altoPantalla) {
        figura.mover(velocidadX, 0);
        
        if(figura.getX() > anchoPantalla - 30 || figura.getX() < 30) {
            velocidadX *= -1;
        }
    }
    
    @Override
    public String getNombre() {
        return "Lineal ️";
    }
}