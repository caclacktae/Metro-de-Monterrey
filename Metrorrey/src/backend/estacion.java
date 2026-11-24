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
    //no veo la utilidad del attr lineas lo dejo porsiaca. -Pablo.V
    public estacion(String nombre, boolean extremoLinea, boolean transbordo) {
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.transbordo = transbordo;
    }
    // getters por si hiceran falta (sigo pensando que los atributos deberían ser privados, los de línea también). -Pablo
    public String getNombreE() {
    	return this.nombre;
    }
    public boolean esExtremo() {
    	return this.extremoLinea;
    }
    public boolean esTransbordo() {
    	return this.transbordo;
    }
}
