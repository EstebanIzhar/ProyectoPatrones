package commands;

import java.util.Stack;

public class ComandoManager {
    private Stack<Comando> historial = new Stack<>();
    private Stack<Comando> rehacer = new Stack<>();
    
    public void ejecutar(Comando cmd) {
        cmd.ejecutar();
        historial.push(cmd);
        rehacer.clear();
        System.out.println(" Comando ejecutado: " + cmd.getNombre());
    }
    
    public void deshacer() {
        if(!historial.isEmpty()) {
            Comando cmd = historial.pop();
            cmd.deshacer();
            rehacer.push(cmd);
            System.out.println(" Deshacer: " + cmd.getNombre());
        } else {
            System.out.println("No hay acciones para deshacer");
        }
    }
    
    public void rehacer() {
        if(!rehacer.isEmpty()) {
            Comando cmd = rehacer.pop();
            cmd.ejecutar();
            historial.push(cmd);
            System.out.println(" Rehacer: " + cmd.getNombre());
        } else {
            System.out.println("No hay acciones para rehacer");
        }
    }
    
    public void limpiar() {
        historial.clear();
        rehacer.clear();
    }
}