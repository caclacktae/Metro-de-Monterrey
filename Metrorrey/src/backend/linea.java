package backend;
import java.util.ArrayList;

public class linea {
    String nombre;
    ArrayList<estacion> estaciones = new ArrayList<estacion>();

    public linea(String nombre, ArrayList<estacion> estaciones) {
        this.nombre = nombre;
        this.estaciones = estaciones;
    }
}
