package backend;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.IntFunction;

public class Linea {
	
    private final String nombre; //nombre de la linea
    private final String id; // L1, L2, L3
    private final Color color;
    private final List<Estacion> estaciones = new ArrayList<>();
    //ArrayList<estacion> estaciones = new ArrayList<estacion>(); //nombre de las estaciones que tiene
    //ArrayList<tramos> tramos=new ArrayList<>(); // cree los tramos, y de momento los he metido en las líneas
   
    public Linea(String id, String nombre, Color color) {
        this.id = id;
        this.nombre = nombre;
        this.color = color;
    }
    
    public void añadirEstacion(Estacion e) {
    	estaciones.add(e);
    	e.lineas.add(id); // vincula la estación a la línea
    }
        
    
    public String getId() {return id; }
    public String getNombre() {return nombre; }
    public Color getColor() {return color;}
    public List<Estacion> getEstaciones() {return estaciones;}
}
        
    