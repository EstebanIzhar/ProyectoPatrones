package factory;

import models.Figura;
import models.Triangulo;

public class TrianguloFactory implements FiguraFactory {
    @Override
    public Figura crearFigura(float x, float y) {
        return new Triangulo(x, y, 40);
    }
    
    @Override
    public String getTipo() {
        return "Triángulo";
    }
}