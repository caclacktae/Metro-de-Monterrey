package backend;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;


public class Linea {
	
    private final String nombre; //nombre de la linea
    private final int id; // L1, L2, L3
    private final Color color;
    private List<Estacion> estaciones = new ArrayList<>();
    private List<Tramo> tramos = new ArrayList<>();
   
    public Linea(int id, String nombre, Color color) {
        this.id = id;
        this.nombre = nombre;
        this.color = color;
    }
    
    public void añadirEstacion(Estacion e) {
    	estaciones.add(e);
    }
    public void añadirTramo(Tramo t){
        tramos.add(t);
    }
        
    
    public int getId() {return id; }
    public String getNombre() {return nombre; }
    public Color getColor() {return color;}
    public List<Estacion> getEstaciones() {return this.estaciones;}
    public List<Tramo> getTramos(){ return this.tramos;}
}
        
    