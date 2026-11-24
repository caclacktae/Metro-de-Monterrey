package backend;
//esto se me ocurre para la hora de calcular los viajes he dejado un par de cosas de idea inicial
//mañana seguiré con esto. -Pablo
public class viaje {
	private estacion origen;
	private estacion destino;
	private String hSalida;
	private String hLlegada;
	private String tiempoAtm;
	private String duracion;
	private double distancia;
	
	public viaje(estacion o, estacion d,String t) {
		origen=o;
		destino=d;
		tiempoAtm=t;
		duracion=calculoDuracion();
		distancia=calculoDistancia(o,d);
		
	}
	public String calculoDuracion() {
		return "";
		}
	
	public int calculoDistancia(estacion o, estacion d) {
		return 0;
	}

}
