package models;

import processing.core.PApplet;

public class Rectangulo extends Figura {
    private float ancho, alto;
    
    public Rectangulo(float x, float y, float ancho, float alto) {
        super(x, y, 100, 255, 100); // Verde
        this.ancho = ancho;
        this.alto = alto;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.fill(colorR, colorG, colorB);
        p.rect(x - ancho/2, y - alto/2, ancho, alto);
    }
    
    @Override
    public String getTipo() {
        return "Rectángulo";
    }
}