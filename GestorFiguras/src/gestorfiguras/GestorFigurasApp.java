package gestorfiguras;

import processing.core.PApplet;
import models.*;
import strategies.*;
import observers.*;
import factory.*;
import commands.*;

import java.util.ArrayList;
import java.util.List;

public class GestorFigurasApp extends PApplet {
    
    // Lista de figuras
    private List<Figura> figuras;
    
    // Observers
    private PanelObserver panelObserver;
    private LoggerObserver loggerObserver;
    
    // Factories
    private List<FiguraFactory> factories;
    
    // Command Manager
    private ComandoManager cmdManager;
    
    // Control
    private int contador = 0;
    
    public static void main(String[] args) {
        PApplet.main(GestorFigurasApp.class);
    }
    
    @Override
    public void settings() {
        size(Config.ANCHO, Config.ALTO);
    }
    
    @Override
    public void setup() {
        surface.setTitle(Config.TITULO);
        
        // Inicializar listas
        figuras = new ArrayList<>();
        factories = new ArrayList<>();
        
        // Configurar FACTORIES
        factories.add(new CirculoFactory());
        factories.add(new RectanguloFactory());
        factories.add(new TrianguloFactory());
        
        // Configurar OBSERVERS
        panelObserver = new PanelObserver(this);
        loggerObserver = new LoggerObserver();
        
        // Configurar COMMAND MANAGER
        cmdManager = new ComandoManager();
        
        // Crear figuras iniciales
        crearFiguraInicial();
        crearFiguraInicial();
        crearFiguraInicial();
    }
    
    private void crearFiguraInicial() {
        // Elegir fábrica aleatoria
        int index = (int)random(factories.size());
        FiguraFactory factory = factories.get(index);
        
        // Posición aleatoria
        float x = random(100, width - 100);
        float y = random(100, height - 150);
        
        // Crear figura usando FACTORY
        Figura figura = factory.crearFigura(x, y);
        
        // Asignar estrategia aleatoria
        asignarEstrategiaAleatoria(figura);
        
        // Registrar observers
        figura.agregarObservador(panelObserver);
        figura.agregarObservador(loggerObserver);
        
        figuras.add(figura);
    }
    
    private void asignarEstrategiaAleatoria(Figura figura) {
        int tipo = (int)random(3);
        switch(tipo) {
            case 0:
                figura.setEstrategia(new ReboteStrategy());
                break;
            case 1:
                figura.setEstrategia(new LinealStrategy());
                break;
            case 2:
                figura.setEstrategia(new AleatorioStrategy());
                break;
        }
    }
    
    @Override
    public void draw() {
        background(Config.COLOR_FONDO);
        
        // Actualizar y dibujar cada figura
        for(int i = 0; i < figuras.size(); i++) {
            Figura f = figuras.get(i);
            
            // Aplicar estrategia de movimiento
            f.moverConEstrategia(width, height);
            
            // Dibujar figura
            f.dibujar(this);
        }
        
        // Dibujar panel de información
        panelObserver.dibujar();
        
        // Mostrar controles
        mostrarControles();
    }
    
    private void mostrarControles() {
        fill(0);
        textSize(12);
        text("Controles:", 10, height - 70);
        text("Click = Crear figura (FACTORY)", 10, height - 55);
        text("Flechas = Mover figura seleccionada", 10, height - 40);
        text("Z = Deshacer | Y = Rehacer (COMMAND)", 10, height - 25);
        text("1,2,3 = Cambiar estrategia (STRATEGY)", 10, height - 10);
    }
    
    @Override
    public void mousePressed() {
        if(mouseButton == LEFT) {
            // COMMAND: Crear figura
            int index = (int)random(factories.size());
            FiguraFactory factory = factories.get(index);
            float x = mouseX;
            float y = mouseY;
            
            Comando cmd = new CrearCommand(figuras, factory, x, y, 
                                          panelObserver, loggerObserver);
            cmdManager.ejecutar(cmd);
        }
    }
    
    @Override
    public void keyPressed() {
        if(figuras.isEmpty()) return;
        
        // Seleccionar la última figura
        Figura figuraSeleccionada = figuras.get(figuras.size() - 1);
        
        // COMMAND: Movimiento con flechas
        if(key == CODED) {
            Comando cmd = null;
            switch(keyCode) {
                case UP:    cmd = new MoverCommand(figuraSeleccionada, 0, -10); break;
                case DOWN:  cmd = new MoverCommand(figuraSeleccionada, 0, 10); break;
                case LEFT:  cmd = new MoverCommand(figuraSeleccionada, -10, 0); break;
                case RIGHT: cmd = new MoverCommand(figuraSeleccionada, 10, 0); break;
            }
            if(cmd != null) cmdManager.ejecutar(cmd);
        }
        
        // STRATEGY: Cambiar estrategia de la última figura
        if(key == '1') {
            figuraSeleccionada.setEstrategia(new ReboteStrategy());
            System.out.println("Estrategia cambiada a: Rebote");
        }
        if(key == '2') {
            figuraSeleccionada.setEstrategia(new LinealStrategy());
            System.out.println("Estrategia cambiada a: Lineal");
        }
        if(key == '3') {
            figuraSeleccionada.setEstrategia(new AleatorioStrategy());
            System.out.println("Estrategia cambiada a: Aleatorio");
        }
        
        // COMMAND: Deshacer/Rehacer
        if(key == 'z' || key == 'Z') cmdManager.deshacer();
        if(key == 'y' || key == 'Y') cmdManager.rehacer();
    }
}