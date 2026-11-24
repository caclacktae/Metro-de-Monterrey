package backend;
import java.util.ArrayList;

public class linea {
    String nombre; //nombre de la linea
    ArrayList<estacion> estaciones = new ArrayList<estacion>(); //nombre de las estaciones que tiene

    public linea(String nombre, ArrayList<estacion> estaciones) {
        this.nombre = nombre;
        this.estaciones = estaciones;
    }
}
