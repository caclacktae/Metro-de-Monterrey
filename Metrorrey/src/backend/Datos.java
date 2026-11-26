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
		"Aztlán",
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
	private final Map<String, double[]> coords = new LinkedHashMap<>();

	private void cargarCoordenadas() {
	    coords.put("Talleres",              new double[]{talleres.getEscalaLatitud(),       talleres.getEscalaLongitud()});
	    coords.put("San Bernabé",           new double[]{sanBernabe.getEscalaLatitud(),     sanBernabe.getEscalaLongitud()});
	    coords.put("Unidad Modelo",         new double[]{unidadModelo.getEscalaLatitud(),   unidadModelo.getEscalaLongitud()});
	    coords.put("Aztlán",                new double[]{aztlan.getEscalaLatitud(),         aztlan.getEscalaLongitud()});
	    coords.put("Penitenciaría",         new double[]{penitenciaria.getEscalaLatitud(),  penitenciaria.getEscalaLongitud()});
	    coords.put("Alfonso Reyes",         new double[]{alfonsoReyes.getEscalaLatitud(),   alfonsoReyes.getEscalaLongitud()});
	    coords.put("Mitras",                new double[]{simonBolivar.getEscalaLatitud(),   simonBolivar.getEscalaLongitud()});
	    coords.put("Simón Bolívar",         new double[]{mitras.getEscalaLatitud(),         mitras.getEscalaLongitud()});
	    coords.put("Hospital",              new double[]{hospital.getEscalaLatitud(),       hospital.getEscalaLongitud()});
	    coords.put("Edison",                new double[]{edison.getEscalaLatitud(),         edison.getEscalaLongitud()});
	    coords.put("Central",               new double[]{central.getEscalaLatitud(),        central.getEscalaLongitud()});
	    coords.put("Cuauhtémoc",            new double[]{cuauhtemoc.getEscalaLatitud(),     cuauhtemoc.getEscalaLongitud()}); // transbordo L1/L2
	    coords.put("Del Golfo",             new double[]{delGolfo.getEscalaLatitud(),       delGolfo.getEscalaLongitud()});
	    coords.put("Félix U.Gómez",         new double[]{felixUGomez.getEscalaLatitud(),    felixUGomez.getEscalaLongitud()}); // transbordo L1/L3
	    coords.put("Parque Fundidora",      new double[]{arenaMonterrey.getEscalaLatitud(), arenaMonterrey.getEscalaLongitud()});
	    coords.put("Y Griega",              new double[]{yGriega.getEscalaLatitud(),        yGriega.getEscalaLongitud()});
	    coords.put("Eloy Cavazos",          new double[]{eloyCavazos.getEscalaLatitud(),    eloyCavazos.getEscalaLongitud()});
	    coords.put("Lerdo De Tejeda",       new double[]{lerdoDeTejada.getEscalaLatitud(),  lerdoDeTejada.getEscalaLongitud()});
	    coords.put("Exposición",            new double[]{exposicion.getEscalaLatitud(),     exposicion.getEscalaLongitud()});

	    coords.put("Sendero",               new double[]{sendero.getEscalaLatitud(),        sendero.getEscalaLongitud()});
	    coords.put("Santiago Tapia",        new double[]{santiagoTapia.getEscalaLatitud(),  santiagoTapia.getEscalaLongitud()});
	    coords.put("San Nicolas",           new double[]{sanNicolas.getEscalaLatitud(),     sanNicolas.getEscalaLongitud()});
	    coords.put("Anáhuac",               new double[]{anahuac.getEscalaLatitud(),        anahuac.getEscalaLongitud()});
	    coords.put("Universidad",           new double[]{universidad.getEscalaLatitud(),    universidad.getEscalaLongitud()});
	    coords.put("Niños Héroes",          new double[]{ninosHeroes.getEscalaLatitud(),    ninosHeroes.getEscalaLongitud()});
	    coords.put("Regina",                new double[]{regina.getEscalaLatitud(),         regina.getEscalaLongitud()});
	    coords.put("Gral. Anaya",           new double[]{gralAnaya.getEscalaLatitud(),      gralAnaya.getEscalaLongitud()});
	    // Cuauhtémoc ya está arriba: NO REPETIR
	    coords.put("Alameda",               new double[]{alameda.getEscalaLatitud(),        alameda.getEscalaLongitud()});
	    coords.put("Fundadores",            new double[]{fundadores.getEscalaLatitud(),     fundadores.getEscalaLongitud()});
	    coords.put("Padre Mier",            new double[]{padreMier.getEscalaLatitud(),      padreMier.getEscalaLongitud()});
	    coords.put("Gral. I. Zaragoza",     new double[]{gralIZaragoza.getEscalaLatitud(),  gralIZaragoza.getEscalaLongitud()}); // transbordo L2/L3

	    coords.put("Hospital Metropolitano",new double[]{hospitalMetropolitano.getEscalaLatitud(), hospitalMetropolitano.getEscalaLongitud()});
	    coords.put("Los Ángeles",           new double[]{losAngeles.getEscalaLatitud(),     losAngeles.getEscalaLongitud()});
	    coords.put("R. Cortines",           new double[]{ruizCortines.getEscalaLatitud(),   ruizCortines.getEscalaLongitud()});
	    coords.put("Col. Moderna",          new double[]{colModerna.getEscalaLatitud(),     colModerna.getEscalaLongitud()});
	    coords.put("Metalúrgicos",          new double[]{metalurgicos.getEscalaLatitud(),   metalurgicos.getEscalaLongitud()});
	    // Félix U.Gómez ya está arriba: NO REPETIR
	    coords.put("Col. Obrera",           new double[]{colObrera.getEscalaLatitud(),      colObrera.getEscalaLongitud()});
	    coords.put("Santa Lucía",           new double[]{santaLucia.getEscalaLatitud(),     santaLucia.getEscalaLongitud()});
	    // Gral. I. Zaragoza ya está arriba: NO repetir
	}
	
	
	// Crea/Obtiene estaciones por nombre, las enlaza y guarda distancias.
	private void agregarLinea(Linea l, String[] nombres, double[] distancias) {
		List<Estacion> lista = new ArrayList<>();
		
		for (int i = 0; i < nombres.length; i++) {
			boolean esExtremo = i==0 || i == nombres.length - 1; // No me deja meterlo en el constructor porque i no es final (ok java)
			// double x = i * 90; // Se puede borrar cuando haya coordenadas reales
			//double[] p = coords.getOrDefault(nombres[i],  new double[] { 120, indiceLinea(l.getId()) * 120 + 40}); // El getoOrDefault es por si todavía no se han metido las coordenadas (para que no pete y tenga algo)
			double[] p = coords.get(nombres[i]);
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
	
