package backend;

public class Estacion {
    public String nombre; // nombre de la estación
    private boolean extremoLinea; // si es extremo de la linea
    private boolean transbordo; // si tiene trasbordo o no
    private int [] lineas;
    private Par<Float,Float> coords;

    //No lo voy a toca aún. 

    // La línea se añade después con lineas.add() 
    //linea[][] lineas; // Si es transbordo, se guardan las lineas a las que pertenece la estación
    
    public Estacion(String nombre, boolean extremoLinea, int[] lineas, float x, float y) {
        this.nombre = nombre;
        this.extremoLinea = extremoLinea;
        this.lineas = lineas;

        if (lineas.length > 1)
            transbordo = true;
        
        coords.setIzq(x);
        coords.setDch(y);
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
    public String nombre()  { return this.nombre; }
    
    public String getNombreE() { return this.nombre; }
    
    public boolean esExtremo() { return this.extremoLinea; }

    public boolean esTransbordo() { return this.transbordo; }
    
    public Par<Float,Float> getCordenadas(){ return this.coords; }

    public int [] getLineas() {return lineas; }

}
