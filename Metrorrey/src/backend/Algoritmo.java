package backend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Algoritmo {

    private final Datos datos;

    public Algoritmo(Datos datos) {
        this.datos = datos;
    }

    public List<Estacion> calcularRuta(Estacion o, Estacion d) {
        Map<Estacion, Double> dist = new HashMap<>();
        Map<Estacion, Estacion> prev = new HashMap<>();
        PriorityQueue<Estacion> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(dist.getOrDefault(a, Double.MAX_VALUE),
                                         dist.getOrDefault(b, Double.MAX_VALUE)));
        dist.put(o, 0.0);
        pq.add(o);

        while (!pq.isEmpty()) {
            Estacion u = pq.poll();
            if (u == d) break;
            for (var ent : datos.vecinos.getOrDefault(u, Map.of()).entrySet()) {
                Estacion v = ent.getKey();
                double nd = dist.get(u) + ent.getValue();
                if (nd < dist.getOrDefault(v, Double.MAX_VALUE)) {
                    dist.put(v, nd);
                    prev.put(v, u);
                    pq.add(v);
                }
            }
        }

        List<Estacion> ruta = new ArrayList<>();
        if (!prev.containsKey(d) && o != d) return ruta; // sin ruta
        for (Estacion at = d; at != null; at = prev.get(at)) ruta.add(0, at);
        return ruta;
    }

    public int contarTrasbordos(List<Estacion> ruta) {
        int t = 0;
        Set<String> lineaActual = null;
        for (Estacion e : ruta) {
            Set<String> comunes = new HashSet<>(e.getLineas());
            if (lineaActual != null) {
                comunes.retainAll(lineaActual);
                if (comunes.isEmpty()) t++;
            }
            lineaActual = e.getLineas();
        }
        return t;
    }
    
    
 // Se podría hacer que calcularRuta delvolviese un objeto con la distancia o que se guardase 
 //   en un atributo de la clase para que no recorra la ruta dos veces pero no estoy para pensar tanto ahora

    public double calcularDistancia(List<Estacion> ruta) { 
    	double distancia = 0.0;
        for (int i = 0; i < ruta.size() - 1; i++) {
            Estacion actual = ruta.get(i);
            Estacion siguiente = ruta.get(i + 1);

            Map<Estacion, Double> vecinos = datos.vecinos.get(actual);
            if (vecinos != null) {
                distancia += vecinos.getOrDefault(siguiente, 0.0);
            }
        }
        return distancia;
    }
}