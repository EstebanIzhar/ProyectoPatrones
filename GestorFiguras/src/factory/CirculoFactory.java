package factory;

import models.Figura;
import models.Circulo;

public class CirculoFactory implements FiguraFactory {
    @Override
    public Figura crearFigura(float x, float y) {
        return new Circulo(x, y, 30);
    }
    
    @Override
    public String getTipo() {
        return "Círculo";
    }
}