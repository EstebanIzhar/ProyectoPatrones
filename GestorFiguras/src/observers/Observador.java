package observers;

import models.Figura;

public interface Observador {
    void actualizar(Figura figura, String evento, Object datos);
}