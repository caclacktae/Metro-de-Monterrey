package backend;
public class conexion {
	public final estacion destino;
	public final linea lineaDestino;
	public final int coste;
	public final String tipo; // "tramo" o "transbordo"

	public conexion(estacion d, linea ld, int c, String t) {
        destino = d;
        lineaDestino = ld; 
        coste = c;
        tipo = t;
    }
}
