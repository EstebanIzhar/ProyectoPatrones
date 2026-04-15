package models;

import processing.core.PApplet;
import strategies.MovimientoStrategy;
import observers.Observador;
import java.util.ArrayList;
import java.util.List;

public abstract class Figura {
    protected float x, y;
    protected int colorR, colorG, colorB;
    protected MovimientoStrategy estrategia;
    
    // Observer
    protected List<Observador> observadores;
    
    public Figura(float x, float y, int r, int g, int b) {
        this.x = x;
        this.y = y;
        this.colorR = r;
        this.colorG = g;
        this.colorB = b;
        this.observadores = new ArrayList<>();
    }
    
    // Métodos abstractos
    public abstract void dibujar(PApplet p);
    public abstract String getTipo();
    
    // STRATEGY
    public void setEstrategia(MovimientoStrategy estrategia) {
        this.estrategia = estrategia;
        notificar("ESTRATEGIA_CAMBIO", estrategia.getNombre());
    }
    
    public void moverConEstrategia(int ancho, int alto) {
        if(estrategia != null) {
            estrategia.mover(this, ancho, alto);
        }
    }
    
    // Movimiento básico
    public void mover(float dx, float dy) {
        this.x += dx;
        this.y += dy;
        notificar("POSICION_CAMBIO", "(" + (int)x + "," + (int)y + ")");
    }
    
    public void setPosicion(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
    // OBSERVER
    public void agregarObservador(Observador obs) {
        observadores.add(obs);
    }
    
    public void removerObservador(Observador obs) {
        observadores.remove(obs);
    }
    
    protected void notificar(String evento, Object datos) {
        for(Observador obs : observadores) {
            obs.actualizar(this, evento, datos);
        }
    }
    
    // Getters
    public float getX() { return x; }
    public float getY() { return y; }
    public int getColorR() { return colorR; }
    public int getColorG() { return colorG; }
    public int getColorB() { return colorB; }
}