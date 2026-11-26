package backend;
/*
 * > clase de los tramos, los atributos origen y destino no tienen un nombre
 * 		demasiado bueno, porque los tramos creados en el main siempre son estaciones contiguas.
 * 	-Collado
 * 
 * > Ahora esta clase está  obsoleta (no se usa en nigún momento).
 * 		La dejo porque no molesta e igual la queréis para algo. 
 * 	-Asier.B
 */
//
public class tramos {
	private Estacion origen;
	private Estacion destino;
	private int distancia;
	public tramos(Estacion o, Estacion d, int m) {
		origen=o;
		destino=d;
		distancia=m;
	}
}
