package backend;
import java.util.*;

public class aEstrella {
    private final redMetro red;

    public aEstrella(redMetro red) {
    	this.red = red; 
    	}

    public viaje buscar(estacion origen, estacion destino) {
        Map<estacion, Integer> distMin = bfsArcosDesde(destino);

        PriorityQueue<nEstrella> abiertos = new PriorityQueue<>();
        Map<nEstrella, Double> gScore = new HashMap<>();
        Map<nEstrella, nEstrella> cameFrom = new HashMap<>();
        Set<nEstrella> cerrados = new HashSet<>();

        for (linea l : red.lineasDe(origen)) {
            nEstrella ini = new nEstrella(origen, l);
            ini.g = 0;
            ini.h = distMin.getOrDefault(origen, 0) * 2.0;
            gScore.put(ini, 0.0);
            abiertos.add(ini);
        }

        nEstrella meta = null;
        while (!abiertos.isEmpty()) {
            nEstrella actual = abiertos.poll();
            if (actual.estacion.equals(destino)) { meta = actual; break; }
            if (cerrados.contains(actual)) continue;
            cerrados.add(actual);

            for (conexion c : red.getVecinos(actual.estacion, actual.lineaActual)) {
                nEstrella vec = new nEstrella(c.destino, c.lineaDestino);
                if (cerrados.contains(vec)) continue;
                double gTent = actual.g + c.coste;
                if (gTent < gScore.getOrDefault(vec, Double.POSITIVE_INFINITY)) {
                    gScore.put(vec, gTent);
                    cameFrom.put(vec, actual);
                    vec.g = gTent;
                    vec.h = distMin.getOrDefault(c.destino, 0) * 2.0;
                    vec.padre = actual;
                    abiertos.add(vec);
                }
            }
        }
        if (meta == null) return null;

        LinkedList<nEstrella> camino = new LinkedList<>();
        for (nEstrella n = meta; n != null; n = cameFrom.get(n)) camino.addFirst(n);
        return new viaje(camino, meta.g);
    }

    private Map<estacion, Integer> bfsArcosDesde(estacion destino) {
        Map<estacion, Integer> d = new HashMap<>();
        Queue<estacion> q = new LinkedList<>();
        d.put(destino, 0); q.add(destino);
        while (!q.isEmpty()) {
            estacion e = q.poll();
            for (linea l : red.lineasDe(e)) {
                for (conexion c : red.getVecinos(e, l)) {
                    if (!d.containsKey(c.destino)) {
                        d.put(c.destino, d.get(e) + 1);
                        q.add(c.destino);
                    }
                }
            }
        }
        return d;
    }
}
