package factory;

import models.Figura;
import models.Rectangulo;

public class RectanguloFactory implements FiguraFactory {
    @Override
    public Figura crearFigura(float x, float y) {
        return new Rectangulo(x, y, 50, 40);
    }
    
    @Override
    public String getTipo() {
        return "Rectángulo";
    }
}