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

    private final Datos datos;
    private final Red red;

    public Algoritmo(Datos datos, Red red) {
        this.datos = datos;
        this.red = red;
    }

    public Viaje calcularRuta(Estacion o, Estacion d) {

    }

    


    private double heuristica(Vertex<Estacion> actual, Vertex<Estacion> destino) {
        double lat1, lat2, long1, long2, resultado;
        final int R = 6371; // radio de la tierra;
        lat1 = actual.element().getCoordenadas().izq();
        long1 = actual.element().getCoordenadas().dch();
        lat2 = destino.element().getCoordenadas().izq();
        long2 = destino.element().getCoordenadas().dch();

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(long2 - long1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                        * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        resultado = R * c * 1000; // convertir a metros

        return resultado;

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