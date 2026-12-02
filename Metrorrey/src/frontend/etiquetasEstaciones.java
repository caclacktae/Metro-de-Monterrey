package frontend;

import java.util.Arrays;
import backend.Estacion;

public class etiquetasEstaciones {
    public static class Posicion {
        public final double x;
        public final double y;
        public final double radianes;
        public final boolean recto;
        public final boolean alineadaDer;

        public Posicion(double x, double y, double radianes, boolean recto, boolean alineadaDer) {
            this.x = x;
            this.y = y;
            this.radianes = radianes;
            this.recto = recto;
            this.alineadaDer = alineadaDer;
        }
    }

    //Lista de las estaciones según las posiciones que queremos ponerle a cada una
    private static final String[] L1_TALLERES_MITRAS = {"Talleres", "San Bernabé", "Unidad Modelo", "Aztlán", "Penitenciaría","Alfonso Reyes", "Simón Bolívar", "Mitras"};
    private static final String[] L1_EDISON_EXPOSICION = {"Edison", "Central", "Cuauhtémoc", "Del Golfo", "Parque Fundidora", "Y Griega", "Eloy Cavazos", "Lerdo De Tejeda", "Exposición"};
    private static final String[] L2_SENDERO_ANAYA = {"Sendero", "Santiago Tapia", "Anáhuac", "Universidad", "Regina", "Niños Héroes", "Gral. Anaya"};
    private static final String[] L2_ALAMEDA_MIER = {"Alameda", "Fundadores", "Padre Mier"};
    private static final String[] L3_OBRERAS_ZARAGOZA = {"Col. Obreras", "Félix U. Gómez", "Santa Lucía", "Gra. Zaragoza"};
    private static final String[] L3_HMET_METALURGICOS = {"Hospital Metropolitano", "Los Ángeles", "Ruíz Cortines", "Col. Moderna", "Metalúrgicos"};

    private static boolean esta(String[] conj, String nom){
        if (nom == null) return false;
        for(String s : conj){
            if(s.equalsIgnoreCase(nom.trim())) return true;
        }
        return false;
    }

    public static Posicion pos(Estacion e) {
        String nombre = e.nombre != null ? e.nombre.trim() : "";
        
        //Estaciones especiales
        if("San Nicolás".equalsIgnoreCase(nombre)) return new Posicion(-14, 0, 0, true, true); //recta izquierda
        if ("Hospital".equalsIgnoreCase(nombre) || "San Nicolás".equalsIgnoreCase(nombre) ||"San Nicolas".equalsIgnoreCase(nombre)) return new Posicion(-14, 0, 0, true, true); //recta izquierda
        if (nombre.toLowerCase().contains("felix") || nombre.toLowerCase().contains("félix")) return new Posicion(4, 14, Math.PI/4, false, false); //diagonal abajo derecha
        if(nombre.toLowerCase().contains("zaragoza")) return new Posicion(4, 14, Math.PI/4, false, false); //diagonal abajo derecha
        //Estaciones por grupos
        if(esta(L1_TALLERES_MITRAS, nombre) || esta(L2_SENDERO_ANAYA, nombre)) return new Posicion(14, 4, 0.0, true, false); //Horizontal derecha
        if(esta(L1_EDISON_EXPOSICION, nombre)) return new Posicion(-2,16,Math.PI/4, false, false); // Diagonal abajo derecha
        if(esta(L2_ALAMEDA_MIER, nombre)) return new Posicion(-10, 14, -Math.PI/4, false, true); // Diagonal abajo izquierda
        if(esta(L3_OBRERAS_ZARAGOZA, nombre)) return new Posicion(4, 14, Math.PI/4, false, false); // Diagonal abajo derecha
        if(esta(L3_HMET_METALURGICOS, nombre)) return new Posicion(14, 4, 0.0, true, false); // Horizontal derecha
        //Prioridad de posición en transbordos
        if (e.lineas != null && (contains(e.lineas,1) || contains(e.lineas,2))) return new Posicion(14, 4, 0.0, true, false); // HOrizontal derecha
        if (e.lineas != null && contains(e.lineas, 3)) return new Posicion(4, 14, Math.PI/4, false, false); //Diagonal abajo derecha
        return new Posicion(-2, 16, Math.PI/4, false, false); // Diagonal abajo derecha
    }
public static boolean contains(int[] array, int buscar) {
    for (int i = 0; i < array.length; i++) {
        if (i == buscar) {
            return true;
        }
    }
    return false;
}

}
