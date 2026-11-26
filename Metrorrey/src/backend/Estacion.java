package backend;

import java.util.LinkedHashSet;
import java.util.Set;

public class Estacion {
    public String nombre; // nombre de la estación
    boolean extremoLinea; // si es extremo de la linea
    boolean transbordo; // si tiene trasbordo o no
    
    public final double x; // Posiciones de las estaciones en el mapa
	public final double y;
    // La línea se añade después con lineas.add() 
    //linea[][] lineas; // Si es transbordo, se guardan las lineas a las que pertenece la estación
    public final Set<String> lineas = new LinkedHashSet<>(); // Lo he cambiado a un set porque es más cómodo teehee! (y me viene mejor si se guarda la línea a la que pertenece aunque no sea un transbordo -Asier.B
    
    public Estacion(String nombre, boolean extremoLinea, boolean transbordo, double x, double y) {
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.transbordo = transbordo;
       // this.lineas = lineas;
        
        this.x = x;
        this.y = y;
    }
    
    
/* COMENTARIOS ------------------------------------------------------------------
 * > no veo la utilidad del attr lineas lo dejo porsiaca.
 * 	-Pablo.V
 *  
 * > El formato no está especificado aún, hay que elegir entre líneas con
 * 		estaciones o estaciones con x líneas, la combinación de ambas es más práctica
 * 		a la hora de crear el a*, las estaciones son vértices donde inciden aristas
 * 		(las líneas), y las líneas son un conjunto de aristas entre vértices, de
 * 		igual manera, se puede modificar cuando se implemente el algorítmo., y las
 * 		líneas son un conjunto de aristas entre vértices, de igual manera, se puede
 * 		modificar cuando se implemente el algorítmo. 
 * 	-J.Vinuesa
 *   
 * > Me cargo este constructor porque la diferencia es que este no pide como atributo
 * 		las líneas a las que pertenece una estación y quiero que todas lo tengan.
 * 	-Asier.B
 * ------------------------------------------------------------------------------  
 */
    
//    public Estacion(String nombre, boolean extremoLinea, boolean transbordo) {
//        this.nombre = nombre;
//        this.extremoLinea = extremoLinea;
//        this.transbordo = transbordo;
//    }
    
    
    
/* COMENTARIOS --------------------------------------------------------------
 * > getters por si hiceran falta (sigo pensando que los atributos deberían ser
 * 		privados, los de línea también).
 * 	-Pablo
 * 
 * > Hazlos privados si quieres 
 * 	-J.Vinuesa
 * 
 * > No sé si los necesitaréis para el Algoritmo así que los dejo. También añado getLineas (que lo necesito)
 * 		 el Override Para poder usar JComboBox y las etiquetas.
 * 	-Asier.B
 * -----------------------------------------------------------------------
 */
    
    
    public String getNombreE() { return this.nombre; }
    
    public boolean esExtremo() { return this.extremoLinea; }

    public boolean esTransbordo() { return this.transbordo; }
    
    public Set<String> getLineas() {return lineas; }
    
    @Override
    public String toString() { return nombre; }
}
