package backend;

import es.upm.aedlib.graph.*;
import java.util.ArrayList;
import java.util.List;

public class Red {
    public UndirectedGraph<Estacion, Tramo> grafo;
    List<Estacion> estaciones = new ArrayList<>();
    List<Tramo> tramos = new ArrayList<>();

    public Red(Linea[] lineas) {

        grafo = new UndirectedAdjacencyListGraph<>();

        for (int i = 0; i < lineas.length; i++) {
            estaciones = lineas[i].getEstaciones();
            tramos = lineas[i].getTramos();

            Vertex<Estacion> anterior = buscarEstacion(estaciones.get(0));

            for (int j = 1; j < estaciones.size(); j++) {
                Vertex<Estacion> actual = buscarEstacion(estaciones.get(j));
                grafo.insertUndirectedEdge(anterior, actual, tramos.get(j - 1));
                anterior = actual;
            }
        }
    }

    private Vertex<Estacion> buscarEstacion(Estacion estacion) {
        for (Vertex<Estacion> v : grafo.vertices()) {
            if (v.element().getNombreE().equals(estacion.getNombreE())) {
                return v;
            }
        }
        return grafo.insertVertex(estacion);
    }
}
