package commands;

public interface Comando {
    void ejecutar();
    void deshacer();
    String getNombre();
}