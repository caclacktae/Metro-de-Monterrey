package backend;
import java.util.List;

//esto se me ocurre para la hora de calcular los viajes he dejado un par de cosas de idea inicial
//mañana seguiré con esto. -Pablo
public class Viaje {
	private List<Estacion> paradas; 
	private Estacion origen;
	private Estacion destino;
	private String hSalida;
	private String hLlegada;
	private float duracion;
	private float distancia;

	public Viaje(Estacion o, Estacion d,List<Estacion> paradas, String t) {
		this.paradas = paradas;
		origen = o;
		destino = d;
		duracion = calculoDuracion();
		distancia = calculoDistancia(o, d);

	}

	public float calculoDuracion() {
		return 0;
	}

	public float calculoDistancia(Estacion o, Estacion d) {

		return 0;
	}

}
// NOTE: corrección de formatos de duración y distancia (double es un float de
// doble precisión, innecesario) y la duración o se da en una unidad numérica
// del palo '3,5' horas, o se da como 3 horas 30 minutos. -J.Vinuesa
