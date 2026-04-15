package models;

import processing.core.PApplet;

public class Triangulo extends Figura {
    private float tamaño;
    
    public Triangulo(float x, float y, float tamaño) {
        super(x, y, 100, 100, 255); // Azul
        this.tamaño = tamaño;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.fill(colorR, colorG, colorB);
        p.triangle(x, y - tamaño/2, 
                   x - tamaño/2, y + tamaño/2, 
                   x + tamaño/2, y + tamaño/2);
    }
    
    @Override
    public String getTipo() {
        return "Triángulo";
    }
}