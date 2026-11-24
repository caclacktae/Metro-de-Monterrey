package backend;

public class estacion {
    String nombre; //nombre de la estación
    boolean extremoLinea; //si es extremo de la linea
    boolean transbordo;
    
    public estacion(String nombre, boolean extremoLinea, boolean transbordo) {
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.transbordo = transbordo;
    }
}
