package backend;
//clase de los tramos, los atributos origen y destino no tienen un nombre demasiado bueno, porque los tramos creados en el main siempre
//son estaciones contiguas. -Collado
public class tramos {
	private estacion origen;
	private estacion destino;
	private int distancia;
	public tramos(estacion o, estacion d, int m) {
		origen=o;
		destino=d;
		distancia=m;
	}
}
