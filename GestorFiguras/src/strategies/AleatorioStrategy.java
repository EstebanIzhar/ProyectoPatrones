package strategies;

import models.Figura;
import java.util.Random;

public class AleatorioStrategy implements MovimientoStrategy {
    private Random rand = new Random();
    private int contador = 0;
    private float dx = 2, dy = 1;
    
    @Override
    public void mover(Figura figura, int anchoPantalla, int altoPantalla) {
        contador++;
        
        // Cambiar dirección cada 50 frames
        if(contador >= 50) {
            dx = rand.nextInt(5) - 2;
            dy = rand.nextInt(5) - 2;
            contador = 0;
        }
        
        figura.mover(dx, dy);
        
        // Evitar que se salga
        if(figura.getX() > anchoPantalla - 30) figura.setPosicion(anchoPantalla - 30, figura.getY());
        if(figura.getX() < 30) figura.setPosicion(30, figura.getY());
        if(figura.getY() > altoPantalla - 80) figura.setPosicion(figura.getX(), altoPantalla - 80);
        if(figura.getY() < 30) figura.setPosicion(figura.getX(), 30);
    }
    
    @Override
    public String getNombre() {
        return "Aleatorio ";
    }
}