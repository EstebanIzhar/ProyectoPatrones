package commands;

import models.Figura;
import observers.Observador;
import factory.FiguraFactory;
import strategies.ReboteStrategy;
import java.util.List;

public class CrearCommand implements Comando {
    private List<Figura> figuras;
    private FiguraFactory factory;
    private float x, y;
    private Observador[] observadores;
    private Figura figuraCreada;
    
    public CrearCommand(List<Figura> figuras, FiguraFactory factory, 
                        float x, float y, Observador... observadores) {
        this.figuras = figuras;
        this.factory = factory;
        this.x = x;
        this.y = y;
        this.observadores = observadores;
    }
    
    @Override
    public void ejecutar() {
        figuraCreada = factory.crearFigura(x, y);
        figuraCreada.setEstrategia(new ReboteStrategy());
        
        for(Observador obs : observadores) {
            figuraCreada.agregarObservador(obs);
        }
        
        figuras.add(figuraCreada);
    }
    
    @Override
    public void deshacer() {
        if(figuraCreada != null) {
            figuras.remove(figuraCreada);
        }
    }
    
    @Override
    public String getNombre() {
        return "Crear " + factory.getTipo();
    }
}