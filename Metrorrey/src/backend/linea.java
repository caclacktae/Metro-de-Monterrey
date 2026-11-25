package backend;
import java.util.ArrayList;

public class linea {
    String nombre; //nombre de la linea
    ArrayList<estacion> estaciones = new ArrayList<estacion>(); //nombre de las estaciones que tiene
    ArrayList<tramos> tramos=new ArrayList<>(); // cree los tramos, y de momento los he metido en las líneas
    public linea(String nombre, ArrayList<estacion> estaciones, ArrayList<tramos> tramos) {
        this.nombre = nombre;
        this.estaciones = estaciones;
        this.tramos=tramos;
    }
    //getters de linea por si hicieran falta. -Pablo
    public String getLinea() {
    	return this.nombre;
    }
    public ArrayList<estacion> getEstaciones(){
    	return this.estaciones;
    }
}
