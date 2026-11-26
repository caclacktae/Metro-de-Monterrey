package backend;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static frontend.coordenadasReales.*;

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
	    coords.put("Talleres",              new double[]{ talleres.getEscalaLatitud(), talleres.getEscalaLongitud() });
	    coords.put("San Bernabé",           new double[]{ 180, 150 });
	    coords.put("Unidad Modelo",         new double[]{ 250, 190 });
	    coords.put("Aztalán",               new double[]{ 320, 230 });
	    coords.put("Penitenciaría",         new double[]{ 390, 270 });
	    coords.put("Alfonso Reyes",         new double[]{ 460, 310 });
	    coords.put("Mitras",                new double[]{ 530, 350 });
	    coords.put("Simón Bolívar",         new double[]{ 600, 390 });
	    coords.put("Hospital",              new double[]{ 670, 430 });
	    coords.put("Edison",                new double[]{ 740, 470 });
	    coords.put("Central",               new double[]{ 810, 510 });
	    coords.put("Cuauhtémoc",            new double[]{ 880, 550 }); // transbordo L1/L2
	    coords.put("Del Golfo",             new double[]{ 950, 590 });
	    coords.put("Félix U.Gómez",         new double[]{1020, 630 }); // transbordo L1/L3
	    coords.put("Parque Fundidora",      new double[]{1090, 670 });
	    coords.put("Y Griega",              new double[]{1160, 710 });
	    coords.put("Eloy Cavazos",          new double[]{1230, 750 });
	    coords.put("Lerdo De Tejeda",       new double[]{1300, 790 });
	    coords.put("Exposición",            new double[]{1370, 830 });

	    coords.put("Sendero",               new double[]{ 100, 900 });
	    coords.put("Santiago Tapia",        new double[]{ 180, 870 });
	    coords.put("San Nicolas",           new double[]{ 260, 840 });
	    coords.put("Anáhuac",               new double[]{ 340, 810 });
	    coords.put("Universidad",           new double[]{ 420, 780 });
	    coords.put("Niños Héroes",          new double[]{ 500, 750 });
	    coords.put("Regina",                new double[]{ 580, 720 });
	    coords.put("Gral. Anaya",           new double[]{ 660, 690 });
	    // Cuauhtémoc ya está arriba: NO REPETIR
	    coords.put("Alameda",               new double[]{ 960, 520 });
	    coords.put("Fundadores",            new double[]{1040, 490 });
	    coords.put("Padre Mier",            new double[]{1120, 460 });
	    coords.put("Gral. I. Zaragoza",     new double[]{1200, 430 }); // transbordo L2/L3

	    coords.put("Hospital Metropolitano",new double[]{ 100, 1300 });
	    coords.put("Los Ángeles",           new double[]{ 200, 1250 });
	    coords.put("R. Cortines",           new double[]{ 300, 1200 });
	    coords.put("Col. Moderna",          new double[]{ 400, 1150 });
	    coords.put("Metalúrgicos",          new double[]{ 500, 1100 });
	    // Félix U.Gómez ya está arriba: NO REPETIR
	    coords.put("Col. Obrera",           new double[]{1100, 640 });
	    coords.put("Santa Lucía",           new double[]{1150, 540 });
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
	
