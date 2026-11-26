package backend;
import java.util.ArrayList;

public class linea {
    String nombre; //nombre de la linea
    ArrayList<estacion> estaciones = new ArrayList<estacion>(); //nombre de las estaciones que tiene
    ArrayList<tramos> tramos=new ArrayList<>();
    public linea(String nombre, ArrayList<estacion> estaciones, ArrayList<tramos> tramos) {
        this.nombre = nombre;
        this.estaciones = estaciones;
        this.tramos=tramos;
    }
    
    public String getLinea() {
    	return this.nombre;
    }
    public ArrayList<estacion> getEstaciones(){
    	return this.estaciones;
    }
    public ArrayList<tramos> getTramos(){return this.tramos;}
    public tramos getTramo(estacion o, estacion d) {
    	for(int i=0;i<tramos.size();i++) {
    		if( tramos.get(i).getOrg().equals(o) && tramos.get(i).getDest().equals(d) ) {
    			return tramos.get(i);
    		}
    	}
    	return null;
    }
}
