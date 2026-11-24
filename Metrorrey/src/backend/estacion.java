package backend;

public class estacion {
<<<<<<< HEAD
    String nombre; // nombre de la estación
    boolean extremoLinea; // si es extremo de la linea
    boolean transbordo; // si tiene trasbordo o no
    linea[][] lineas; // Si es transbordo, se guardan las lineas a las que pertenece la estación

    public estacion(String nombre, boolean extremoLinea, boolean transbordo, linea[][] lineas) {
=======
    String nombre; //nombre de la estación
    boolean extremoLinea; //si es extremo de la linea
    boolean transbordo; //si tiene trasbordo o no
    //int [] lineas; //Si es transbordo, se guardan las lineas a las que pertenece la estación
    
    public estacion(String nombre, boolean extremoLinea, boolean transbordo) {
>>>>>>> d100221 (	modified:   Metrorrey/src/backend/estacion.java)
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.transbordo = transbordo;
    }

    // >no veo la utilidad del attr lineas lo dejo porsiaca. -Pablo.V
    // El formato no está especificado aún, hay que elegir entre líneas con
    // estaciones o estaciones con x líneas, la combinación de ambas es más práctica
    // a la hora de crear el a*, las estaciones son vértices donde inciden aristas
    // (las líneas), y las líneas son un conjunto de aristas entre vértices, de
    // igual manera, se puede modificar cuando se implemente el algorítmo., y las
    // líneas son un conjunto de aristas entre vértices, de igual manera, se puede
    // modificar cuando se implemente el algorítmo. -J.Vinuesa
    public estacion(String nombre, boolean extremoLinea, boolean transbordo) {
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.transbordo = transbordo;
    }

    // >getters por si hiceran falta (sigo pensando que los atributos deberían ser
    // privados, los de línea también).-Pablo
    // Hazlos privados si quieres -J.Vinuesa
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

