package backend;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static backend.coordenadas.* ;
import static backend.coordenadasReales.* ;

public class Datos {
	

	// Lo que consume la GUI
	public final Map<String, Estacion> estaciones = new LinkedHashMap<>();
	public final Map<String, List<Estacion>> lineas = new LinkedHashMap<>();
	public final Map<String, Color> colores = new LinkedHashMap<>();
	
	// Movidas para A*
	public final Map<Estacion, Map<Estacion, Double>> vecinos = new LinkedHashMap<>();
	
	public Collection<Estacion> getEstaciones() { return estaciones.values(); }
	
	public void cargar() {
		
		cargarCoordenadas();
		
		// Línea 1
		
		Linea l1 = new Linea("L1", "Línea 1", new Color(0x2B8A3E));
		agregarLinea(l1, new String[] {"Talleres",
		"San Bernabé",
		"Unidad Modelo",
		"Aztalán",
		"Penitenciaría",
		"Alfonso Reyes", 
		"Mitras", 
		"Simón Bolívar", 
		"Hospital", 
		"Edison", 
		"Central", 
		"Cuauhtémoc", 
		"Del Golfo", 
		"Félix U.Gómez", 
		"Parque Fundidora",
		"Y Griega",
		"Eloy Cavazos",
		"Lerdo De Tejeda",
		"Exposición"}, 
		new double[] { 1500.0, 750.0, 900.0, 1100.0, 800.0, 1100.0, 791.0,762.0,1390.0,942.0,800.0,900.0,900.0,900.0,850.0,1600.0,1300.0,580.0});
		
		// Linea 2
		Linea l2 = new Linea("L2", "Línea 2", new Color(0x1C7ED6));
		agregarLinea(l2, new String[] { "Sendero",
				"Santiago Tapia",
				"San Nicolas",
				"Anáhuac",
				"Universidad",
				"Niños Héroes",
				"Regina",
				"Gral. Anaya",
				"Cuauhtémoc",
				"Alameda",
				"Fundadores",
				"Padre Mier",
				"Gral. I. Zaragoza"},
				new double[]{1099,850,1400,1850,500,1000,1300,1200,650,460,570,570});
		
		// LINEA 3
		 Linea l3 = new Linea("L3", "Línea 3", new Color(0xE8590C));
	        agregarLinea(l3,
	            new String[]{"Hospital Metropolitano",
	            		"Los Ángeles",
	            		"R. Cortines",
	            		"Col. Moderna",
	                    "Metalúrgicos",
	                    "Félix U.Gómez",
	                    "Col. Obrera",
	                    "Santa Lucía",
	                    "Gral. I. Zaragoza"},
	            new double[]{3300,760,608,1300,800,352,710,1200});
	    }
	
	// Coordenadas (x, y) en "unidades de mapa" por nombre de estación.
	// TODO Cambiar las coordenadas por las reales. LAS QUE ESTÄN PUESTAS ME LAS HE INVENTADO
	private final Map<String, double[]> coords = new LinkedHashMap<>();

	private void cargarCoordenadas() {
	    coords.put("Talleres",              new double[]{talleres.getEscalaLongitud(), talleres.getEscalaLatitud()});
	    coords.put("San Bernabé",           new double[]{sanBernabe.getEscalaLongitud(), sanBernabe.getEscalaLatitud()});
	    coords.put("Unidad Modelo",         new double[]{unidadModelo.getEscalaLongitud(), unidadModelo.getEscalaLatitud()});
	    coords.put("Aztlán",               new double[]{aztlan.getEscalaLongitud(), aztlan.getEscalaLatitud()});
	    coords.put("Penitenciaría",         new double[]{penitenciaria.getEscalaLongitud(), penitenciaria.getEscalaLatitud()});
	    coords.put("Alfonso Reyes",         new double[]{alfonsoReyes.getEscalaLongitud(), alfonsoReyes.getEscalaLatitud()});
	    coords.put("Mitras",                new double[]{simonBolivar.getEscalaLongitud(), simonBolivar.getEscalaLatitud()});
	    coords.put("Simón Bolívar",         new double[]{mitras.getEscalaLongitud(), mitras.getEscalaLatitud()});
	    coords.put("Hospital",              new double[]{hospital.getEscalaLongitud(), hospital.getEscalaLatitud()});
	    coords.put("Edison",                new double[]{edison.getEscalaLongitud(), edison.getEscalaLatitud()});
	    coords.put("Central",               new double[]{central.getEscalaLongitud(), central.getEscalaLatitud()});
	    coords.put("Cuauhtémoc",            new double[]{cuauhtemoc.getEscalaLongitud(), cuauhtemoc.getEscalaLatitud()}); // transbordo L1/L2
	    coords.put("Del Golfo",             new double[]{delGolfo.getEscalaLongitud(), delGolfo.getEscalaLatitud()});
	    coords.put("Félix U.Gómez",         new double[]{felixUGomez.getEscalaLongitud(), felixUGomez.getEscalaLatitud()}); // transbordo L1/L3
	    coords.put("Parque Fundidora",      new double[]{arenaMonterrey.getEscalaLongitud(), arenaMonterrey.getEscalaLatitud()});
	    coords.put("Y Griega",              new double[]{yGriega.getEscalaLongitud(), yGriega.getEscalaLatitud()});
	    coords.put("Eloy Cavazos",          new double[]{eloyCavazos.getEscalaLongitud(), eloyCavazos.getEscalaLatitud()});
	    coords.put("Lerdo De Tejeda",       new double[]{lerdoDeTejada.getEscalaLongitud(), lerdoDeTejada.getEscalaLatitud()});
	    coords.put("Exposición",            new double[]{exposicion.getEscalaLongitud(), exposicion.getEscalaLatitud()});

	    coords.put("Sendero",               new double[]{sendero.getEscalaLongitud(), sendero.getEscalaLatitud()});
	    coords.put("Santiago Tapia",        new double[]{santiagoTapia.getEscalaLongitud(), santiagoTapia.getEscalaLatitud()});
	    coords.put("San Nicolas",           new double[]{sanNicolas.getEscalaLongitud(), sanNicolas.getEscalaLatitud()});
	    coords.put("Anáhuac",               new double[]{anahuac.getEscalaLongitud(), anahuac.getEscalaLatitud()});
	    coords.put("Universidad",           new double[]{universidad.getEscalaLongitud(), universidad.getEscalaLatitud()});
	    coords.put("Niños Héroes",          new double[]{ninosHeroes.getEscalaLongitud(), ninosHeroes.getEscalaLatitud()});
	    coords.put("Regina",                new double[]{regina.getEscalaLongitud(), regina.getEscalaLatitud()});
	    coords.put("Gral. Anaya",           new double[]{gralAnaya.getEscalaLongitud(), gralAnaya.getEscalaLatitud()});
	    // Cuauhtémoc ya está arriba: NO REPETIR
	    coords.put("Alameda",               new double[]{alameda.getEscalaLongitud(), alameda.getEscalaLatitud()});
	    coords.put("Fundadores",            new double[]{fundadores.getEscalaLongitud(), fundadores.getEscalaLatitud()});
	    coords.put("Padre Mier",            new double[]{padreMier.getEscalaLongitud(), padreMier.getEscalaLatitud()});
	    coords.put("Gral. I. Zaragoza",     new double[]{gralIZaragoza.getEscalaLongitud(), gralIZaragoza.getEscalaLatitud()}); // transbordo L2/L3

	    coords.put("Hospital Metropolitano",new double[]{hospitalMetropolitano.getEscalaLongitud(), hospitalMetropolitano.getEscalaLatitud()});
	    coords.put("Los Ángeles",           new double[]{losAngeles.getEscalaLongitud(), losAngeles.getEscalaLatitud()});
	    coords.put("R. Cortines",           new double[]{ruizCortines.getEscalaLongitud(), ruizCortines.getEscalaLatitud()});
	    coords.put("Col. Moderna",          new double[]{colModerna.getEscalaLongitud(), colModerna.getEscalaLatitud()});
	    coords.put("Metalúrgicos",          new double[]{metalurgicos.getEscalaLongitud(), metalurgicos.getEscalaLatitud()});
	    // Félix U.Gómez ya está arriba: NO REPETIR
	    coords.put("Col. Obrera",           new double[]{colObrera.getEscalaLongitud(), colObrera.getEscalaLatitud()});
	    coords.put("Santa Lucía",           new double[]{santaLucia.getEscalaLongitud(), santaLucia.getEscalaLatitud()});
	    // Gral. I. Zaragoza ya está arriba: NO repetir
	}
	
	
	// Crea/Obtiene estaciones por nombre, las enlaza y guarda distancias.
	private void agregarLinea(Linea l, String[] nombres, double[] distancias) {
		List<Estacion> lista = new ArrayList<>();
		
		for (int i = 0; i < nombres.length; i++) {
			boolean esExtremo = i==0 || i == nombres.length - 1; // No me deja meterlo en el constructor porque i no es final (ok java)
			double x = i * 90; // Se puede borrar cuando haya coordenadas reales
			double[] p = coords.getOrDefault(nombres[i],  new double[] { x, indiceLinea(l.getId()) * 120 + 40}); // El getoOrDefault es por si todavía no se han metido las coordenadas (para que no pete y tenga algo)
			Estacion e = estaciones.computeIfAbsent(nombres[i], n -> new Estacion(n, esExtremo, false, p[0], p[1]));
			// Marca trasbordo si ya pertenece a otra línea
			if (!e.lineas.isEmpty() && !e.lineas.contains(l.getId())) e.transbordo = true;
			l.añadirEstacion(e);
			lista.add(e);
			
		}
		
		for (int i = 0; i< lista.size() - 1; i++) {
			Estacion a = lista.get(i), b = lista.get(i + 1);
			vecinos.computeIfAbsent(a, k -> new LinkedHashMap<>()).put(b, distancias[i]);
			vecinos.computeIfAbsent(b,  k -> new LinkedHashMap<>()).put(a,  distancias[i]);
		}
		
		lineas.put(l.getId(), lista);
		colores.put(l.getId(), l.getColor());
	}
	
	private int indiceLinea(String id) {
		return id.equals("L1") ? 0 : id.equals("L2") ? 1 : 2; 
	}
}
	
