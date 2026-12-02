package backend;

import java.util.List;

public class Viaje {
	private List<Estacion> paradas;
	private Estacion origen;
	private Estacion destino;
	private float duracion;
	private float distancia;
	private int transbordos;

	public Viaje(Estacion origen, Estacion destino, List<Estacion> paradas, float duracion, float distancia,
			int transbordos) {
		this.origen = origen;
		this.destino = destino;
		this.paradas = paradas;
		this.duracion = duracion;
		this.distancia = distancia;
		this.transbordos = transbordos;

	}

	public Estacion getOrigen() {
		return this.origen;
	}

	public Estacion getDestino() {
		return this.destino;
	}

	public List<Estacion> getParadas() {
		return this.paradas;
	}

	public float getDuracion() {
		return this.duracion;
	}

	public float getDistancia() {
		return this.distancia;
	}

	public int getTransbordos() {
		return this.transbordos;
	}

}
