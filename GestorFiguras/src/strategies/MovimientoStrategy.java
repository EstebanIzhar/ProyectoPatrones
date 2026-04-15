package strategies;

import models.Figura;

public interface MovimientoStrategy {
    void mover(Figura figura, int anchoPantalla, int altoPantalla);
    String getNombre();
}