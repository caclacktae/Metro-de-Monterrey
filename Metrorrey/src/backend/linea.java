package backend;
import java.util.ArrayList;

public class linea {
    String nombre; //nombre de la linea
<<<<<<< HEAD
    ArrayList<estacion> estaciones = new ArrayList<estacion>(); //nombre de las estaciones que tiene
    ArrayList<tramos> tramos=new ArrayList<>(); // cree los tramos, y de momento los he metido en las líneas
    public linea(String nombre, ArrayList<estacion> estaciones, ArrayList<tramos> tramos) {
=======
    ArrayList<estacion> estaciones = new ArrayList<estacion>(); //lista de estaciones que tiene

    public linea(String nombre, ArrayList<estacion> estaciones) {
>>>>>>> d100221 (	modified:   Metrorrey/src/backend/estacion.java)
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
