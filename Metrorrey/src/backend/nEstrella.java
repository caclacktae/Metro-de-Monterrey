package backend;
//de momento esto ni idea es puritita ia otro día miraré esto mejor pero teóricamente son los nodos del grafo
public class nEstrella implements Comparable<nEstrella> {
    final estacion estacion;
    final linea lineaActual;
    double g, h;
    nEstrella padre;

    public nEstrella(estacion e, linea l) { estacion = e; lineaActual = l; }
    public double f() { return g + h; }

    @Override public int compareTo(nEstrella o) { return Double.compare(f(), o.f()); }

    @Override public boolean equals(Object o) {
        if (!(o instanceof nEstrella)) return false;
        nEstrella n = (nEstrella) o;
        return estacion.equals(n.estacion) && lineaActual.equals(n.lineaActual);
    }
    @Override public int hashCode() {
        return java.util.Objects.hash(estacion, lineaActual);
    }
}
