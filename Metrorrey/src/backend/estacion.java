package backend;

public class estacion {
    String nombre; //nombre de la estación
    boolean extremoLinea; //si es extremo de la linea
    boolean transbordo; //si tiene trasbordo o no
    linea[][] lineas; //Si es transbordo, se guardan las lineas a las que pertenece la estación
    
    public estacion(String nombre, boolean extremoLinea, boolean transbordo, linea[][] lineas) {
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.transbordo = transbordo;
        this.lineas = lineas;
    }
}
