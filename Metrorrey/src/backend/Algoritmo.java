package backend;

import es.upm.aedlib.graph.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Algoritmo {

    private final Red red;

    private static final float velocidad_media = 9.72f; // 35 km/h en metros por segundo
    private static final float tiempo_parada = 20.0f; // tiempo gastado por parada
    private static final float tiempo_transbordo = 180.0f;

    public Algoritmo(Red red) {
        this.red = red;
    }

    private record Estado(Vertex<Estacion> vertice, int idLinea) {
    }

    private static class NodoAStar implements Comparable<NodoAStar> {
        final Estado estado;
        final double g;
        final double f;
        final NodoAStar padre;
        final Edge<Tramo> aristaLlegada;

        NodoAStar(Estado estado, double g, double f, NodoAStar padre, Edge<Tramo> aristaLlegada) {
            this.estado = estado;
            this.g = g;
            this.f = f;
            this.padre = padre;
            this.aristaLlegada = aristaLlegada;
        }

        @Override
        public int compareTo(NodoAStar otro) {
            return Double.compare(this.f, otro.f);
        }
    }

    public Viaje calcularRuta(Estacion o, Estacion d) {
        Vertex<Estacion> origen = buscarEstacion(o);
        Vertex<Estacion> destino = buscarEstacion(d);

        if (origen == null || destino == null) {
            return null;
        }

        PriorityQueue<NodoAStar> abiertos = new PriorityQueue<>();
        Set<Estado> cerrados = new HashSet<>();
        Map<Estado, Double> mejorG = new HashMap<>();

        Estado estadoInicial = new Estado(origen, -1);
        mejorG.put(estadoInicial, 0.0);
        abiertos.add(new NodoAStar(estadoInicial, 0.0, heuristica(origen, destino), null, null));

        while (!abiertos.isEmpty()) {
            NodoAStar actual = abiertos.poll();

            if (cerrados.contains(actual.estado)) {
                continue;
            }

            if (actual.estado.vertice().equals(destino)) {
                return reconstruirViaje(actual);
            }

            cerrados.add(actual.estado);

            for (Edge<Tramo> arista : red.grafo.edges(actual.estado.vertice())) {
                Vertex<Estacion> vecino = red.grafo.opposite(actual.estado.vertice(), arista);
                Tramo tramo = arista.element();

                int idLineaTramo = tramo.getId().izq();

                // Coste en segundos: tiempo de recorrido + parada en la estación de llegada
                double costeTramo = tramo.getDistancia() / velocidad_media
                        + tiempo_parada;

                double penalizacion = 0.0;
                if (actual.estado.idLinea() != -1 && actual.estado.idLinea() != idLineaTramo) {
                    penalizacion = tiempo_transbordo;
                }

                Estado estadoVecino = new Estado(vecino, idLineaTramo);
                if (cerrados.contains(estadoVecino)) {
                    continue;
                }

                double gTentativo = actual.g + costeTramo + penalizacion;

                if (gTentativo < mejorG.getOrDefault(estadoVecino, Double.POSITIVE_INFINITY)) {
                    mejorG.put(estadoVecino, gTentativo);
                    double f = gTentativo + heuristica(vecino, destino);
                    abiertos.add(new NodoAStar(estadoVecino, gTentativo, f, actual, arista));
                }
            }
        }

        return null;
    }

    private Viaje reconstruirViaje(NodoAStar nodoDestino) {
        List<Estacion> paradas = new ArrayList<>();
        List<Tramo> tramos = new ArrayList<>();
        double distanciaReal = 0.0;

        NodoAStar cursor = nodoDestino;
        while (cursor != null) {
            paradas.add(0, cursor.estado.vertice().element());
            if (cursor.aristaLlegada != null) {
                Tramo t = cursor.aristaLlegada.element();
                tramos.add(0, t);
                distanciaReal += t.getDistancia();
            }
            cursor = cursor.padre;
        }

        // Transbordos: cambios de id de línea entre tramos consecutivos
        int transbordos = 0;
        for (int i = 1; i < tramos.size(); i++) {
            if (tramos.get(i - 1).getId().izq() != tramos.get(i).getId().izq()) {
                transbordos++;
            }
        }

        // La duración es directamente el g del nodo destino (ya en segundos),
        // descontando la parada en la estación final (no debe contarse).
        float segundosTotales = (float) Math.max(0.0, nodoDestino.g - tiempo_parada);
        segundosTotales += 120.0f; // se le añaden dos minutos de espera inicial.
        float duracionMinutos = segundosTotales / 60.0f;

        Estacion estacionOrigen = paradas.get(0);
        Estacion estacionDestino = paradas.get(paradas.size() - 1);

        return new Viaje(estacionOrigen, estacionDestino, paradas,
                duracionMinutos, (float) distanciaReal, transbordos);
    }

    /**
     * Heurística admisible: tiempo mínimo en segundos si se pudiese ir
     * en línea recta a la velocidad media. De esta forma, se puede tener en cuenta
     * el tiempo perdido en transbordos y el tiempo que emplea el tren en cada
     * estación de media.
     */
    private double heuristica(Vertex<Estacion> actual, Vertex<Estacion> destino) {
        final double R = 6_371_000.0; // radio de la Tierra en metros

        double lat1 = actual.element().getCoordenadasReales().izq();
        double lon1 = actual.element().getCoordenadasReales().dch();
        double lat2 = destino.element().getCoordenadasReales().izq();
        double lon2 = destino.element().getCoordenadasReales().dch();

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                        * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        double distanciaMetros = R * c;
        return distanciaMetros / velocidad_media; // segundos
    }

    private Vertex<Estacion> buscarEstacion(Estacion estacion) {
        for (Vertex<Estacion> v : red.grafo.vertices()) {
            if (v.element().getNombreE().equals(estacion.getNombreE())) {
                return v;
            }
        }
        return null;
    }
}