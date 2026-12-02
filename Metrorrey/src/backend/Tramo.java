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
public class Tramo {
	private Par<Integer,Integer> id;
	private Estacion origen;
	private Estacion destino;
	private float distancia;

	public Tramo(Par<Integer,Integer> id, Estacion origen, Estacion destino, float distancia) {
		this.id = id;
		this.origen = origen;
		this.destino = destino;
		this.distancia = distancia;
	}

	public Par<Integer, Integer> getId(){
		return this.id;
	}
	public Estacion getOrigen(){
		return this.origen;
	}

	public Estacion getDestino(){
		return this.destino;
	}

	public float getDistancia(){
		return this.distancia;
	}


}
