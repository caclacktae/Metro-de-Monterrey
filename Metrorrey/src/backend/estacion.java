package backend;

public class estacion {
    String nombre; //nombre de la estación
    boolean finLinea;
    boolean transbordo;
    
    public estacion(String nombre, boolean finLinea, boolean transbordo) {
        this.nombre = nombre;
        this.finLinea = finLinea;
        this.transbordo = transbordo;
    }
}
