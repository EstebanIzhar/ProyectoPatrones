package models;

import processing.core.PApplet;

public class Circulo extends Figura {
    private float radio;
    
    public Circulo(float x, float y, float radio) {
        super(x, y, 255, 100, 100); // Rojo
        this.radio = radio;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.fill(colorR, colorG, colorB);
        p.ellipse(x, y, radio * 2, radio * 2);
    }
    
    @Override
    public String getTipo() {
        return "Círculo";
    }
}