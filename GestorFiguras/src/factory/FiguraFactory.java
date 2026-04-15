package factory;

import models.Figura;

public interface FiguraFactory {
    Figura crearFigura(float x, float y);
    String getTipo();
}