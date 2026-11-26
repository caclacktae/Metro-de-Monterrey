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
		public estacion getOrg() {
		return origen;
	}
	public estacion getDest() {
		return destino;
	}
	public int getDistancia() {
		return distancia;
	}
	//t=e/v -> t=distancia(metros)/35km/h ->t(segundos)=metros/9'7222 (m/s) 
	public double getDuracion() {
		return distancia/9.7222;
	}
}
