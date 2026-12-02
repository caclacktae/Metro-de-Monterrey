package frontend;

import javax.swing.*;

import backend.Algoritmo;
import backend.Datos;
import backend.Estacion;
import backend.Red;
import backend.Viaje;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Graphics2D.*;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.awt.Stroke;
import java.awt.Image;

/* 
 *	Uso de las bibliotecas:
 *		Swing => menus, combos y botones
 * 		Graphics2D => mapa
 */

/*
 *	Funciones Implementadas:
 * 		Zoom con la rueda
 * 		Arrastrar click para mover mapa
 * 		Click en estaciones para elegir el origen y eldestino
 * 		Ruta con menos paradas resaltada
 */

public class GUI extends JFrame {

	/*
	 *	PANEL DEL MAPA
	 *		Dibuja las líneas del mapa, las estaciones, la ruta y gestiona las funciones del ratón
	 */

	static class MapaPanel extends JPanel {
		
		private final Collection<Estacion> estaciones; //todas las estaciones
		private final Map<String, List<Estacion>> lineas; //asocia la linea a cada estación, siguiendo el orden
		private final Map<String, Color> colores; //asocia la linea al color
		
		private double zoom = 1.0, offX = 0, offY = 0; //transformación de la vista
		//Estado de la selección de la ruta
		private List<Estacion> ruta = Collections.emptyList(); //ruta calculada, vacia = no hay ruta
		private Estacion origen, destino, hover; //Estacion bajo el ratón
		private Consumer<Estacion> alSeleccionar = e -> {};

		private Point pressPoint, lastPoint; //Variables que almacenan los puntos: donde se pulsó y su ultima posición
		private boolean arrastrando; 
		private boolean vistaInicial = false; //Ajusta la vista la primera vez solo
		
		private final Image fondo = new ImageIcon(GUI.class.getResource("/img/fondo.png")).getImage();

		MapaPanel(Collection<Estacion> estaciones, Map<String, List<Estacion>> lineas, Map<String, Color> colores) {
			this.estaciones = estaciones;
			this.lineas = lineas;
			this.colores = colores;
			setBackground(new Color(0xD3D3D3)); // Color del fondo del mapa
			ToolTipManager.sharedInstance().registerComponent(this);

			MouseAdapter ma = new MouseAdapter() {//Gestor de eventos del ratón: click, arraste, movimiento y rueda
				/*
				 * Al pulsar: guarda el punto inicial y reinicia el estado de arrastre
				 */
				@Override
				public void mousePressed(MouseEvent e) {
					pressPoint = lastPoint = e.getPoint();
					arrastrando = false;

				}
				
				/* 
				 *	Al arrastrar: si se mueve más de 4 píxeles, se considera arrastre, y se desplaza el mapa, sumando el movimiento al offset 
				 */
				@Override
				public void mouseDragged(MouseEvent e) {
					if (pressPoint == null)
						return;
					if (!arrastrando && e.getPoint().distance(pressPoint) > 4)
						arrastrando = true;
					if (arrastrando) {
						offX += e.getX() - lastPoint.x;
						offY += e.getY() - lastPoint.y;
						repaint();
					}
					lastPoint = e.getPoint();

				}

				/*
				 * Al soltar: si es un click, selecciona la estación bajo el cursor
				 */
				@Override
				public void mouseReleased(MouseEvent e) {
					if (!arrastrando) {
						Estacion s = estacionEn(e.getPoint());
						if (s != null)
							alSeleccionar.accept(s);
					}
					arrastrando = false;
				}

				/*
				 * Al mover: calcula: hover, tooltip y el cursor
				 */
				@Override
				public void mouseMoved(MouseEvent e) {
					Estacion s = estacionEn(e.getPoint());
					if (s != hover) {
						hover = s;
						setToolTipText(s == null ? null : s.nombre + " (" + String.join(", ", s.getLineas() + ")"));
						setCursor(Cursor.getPredefinedCursor(s == null ? Cursor.DEFAULT_CURSOR : Cursor.HAND_CURSOR));
						repaint();

					}
				}

				/*
				 * Rueda: el centro es el cursor. Hacia arriba: zoom in x1.1, Hacia abajo: zoom out /1.1
				 */
				@Override
				public void mouseWheelMoved(MouseWheelEvent e) {
					double factor = e.getWheelRotation() < 0 ? 1.1 : 1 / 1.1;
					zoomEn(e.getX(), e.getY(), factor);
				}
			};

			addMouseListener(ma);
			addMouseMotionListener(ma);
			addMouseWheelListener(ma);

			addComponentListener(new ComponentAdapter() {//La primera vez que el panel tiene tamaño real, encaja el mapa completo
				@Override
				public void componentResized(ComponentEvent e) {
					if (!vistaInicial && getWidth() > 0) {
						ajustarVista();
						vistaInicial = true;
					}
				}
			});
		}

		void setAlSeleccionar(Consumer<Estacion> c) { this.alSeleccionar = c; } //Guarda la función que se ejecuta al hacer click sobre una estación
		
		void setRuta(List<Estacion> ruta, Estacion origen, Estacion destino) { //Actualiza la ruta resaltada, las estaciones de origen y destino y repinta
			this.ruta = ruta;
			this.origen = origen;
			this.destino = destino;
			repaint();
		}

		/** 
		 * Hace zoom en un punto exacto dependiendo de las parámetros
		 * @param sx Posición x del punto en el que se quiere hacer zoom
		 * @param sy Posición y del punto en el que se quiere hacer zoom
		 * @param factor Cuánto zoom se quiere hacer (Positivo o negativo)
		 */
		void zoomEn(double sx, double sy, double factor) {
			double nuevo = Math.max(0.3, Math.min(6.0, zoom * factor)); //limites de zoom
			double f = nuevo / zoom;	//factor real
			offX = sx - (sx - offX) * f;	//nuevo offset, evita que el punto se mueva
			offY = sy - (sy - offY) * f;
			zoom = nuevo;
			repaint();

		}

		/**
		 * Hace zoom al centro del mapa
		 * @param factor Cuánto zoom se quiere hacer (Positivo o negativo)
		 */
		void zoomCentro(double factor) {
			zoomEn(getWidth() / 2.0, getHeight() / 2.0, factor);
		}

		/**
		 * Centra y escala el mapa para que quepa completo dentro del panel
		 */
		void ajustarVista() {
			double minX = Double.MAX_VALUE, minY = Double.MAX_VALUE, maxX = -minX, maxY = -minY; //Calcula el rectángulo que contiene las estaciones
			for (Estacion e : estaciones) {
				minX = Math.min(minX, e.getCoordenadas().izq());
				maxX = Math.max(maxX, e.getCoordenadas().izq());
				minY = Math.min(minY, e.getCoordenadas().dch());
				maxY = Math.max(maxY, e.getCoordenadas().dch());
			}

			double margen = 90;	//Espacio libre alrededor del mapa
			double w = maxX - minX + margen * 2, h = maxY - minY + margen * 2; // zoom que hace caber ancho y alto
			zoom = Math.min(getWidth() / w, getHeight() / h);
			//Offsets que centran el mapa en el panel
			offX = (getWidth() - (maxX - minX) * zoom) / 2 - minX * zoom;
			offY = (getHeight() - (maxY - minY) * zoom) / 2 - minY * zoom;
			repaint();

		}
		
		/**
		 * Calcula qué estación está más cerca del punto pasado
		 * @param p El <code> Point </code> del que se calcula la distancia
		 * @return La estación más cercana
		 */
		private Estacion estacionEn(Point p) {
			double wx = (p.x - offX) / zoom, wy = (p.y - offY) / zoom; //	Convierte las coordenadas de la pantalla a coordenadas del mapa (deshace el offset y el zoom)
			Estacion mejor = null;
			double mejorD = 12; // Este es el radio de detección en unidades del mapa
			for (Estacion e : estaciones) {
				double d = Math.hypot(e.getCoordenadas().izq() - wx, e.getCoordenadas().dch() - wy);
				if (d < mejorD) {
					mejorD = d;
					mejor = e;
				}
			}
			return mejor;
		}

		/**
		 * dibuja el mapa: líneas, ruta resaltada, estaciones y etiquetas
		 */
		@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g); //	Fondo
				Graphics2D g2 = (Graphics2D) g.create();	//	Copia para no modificar el original
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
				//	Todo lo que se dibuje después, está en coordenadas del mapa
				g2.translate(offX, offY);
				g2.scale(zoom, zoom);

				// Fondo en las coordenadas del mapa
				g2.drawImage(fondo,  -310, -210, 1120, 950,  null);
				boolean hayRuta = ruta != null && ruta.size() > 1;
				Color grisOscuro = new Color(0x888888); //Color para las estaciones que no pertenecen a la ruta
				
				// LINEAS: Se mantiene el color de las líneas original en la ruta
				g2.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
				for(var entrada : lineas.entrySet()) {
					
					Color colorLinea = colores.getOrDefault(entrada.getKey(), grisOscuro); //COge el color original o si no, gris
					List<Estacion> estLista = entrada.getValue();

					for(int i = 0; i < estLista.size() - 1; i++) { //Recorre los segmentos por pares de estaciones
						Estacion a = estLista.get(i), b = estLista.get(i + 1);
						boolean enRuta = false;
						if(hayRuta) { //Si existe la ruta, comprueba por pares, si forma parte de la ruta
							for(int r = 0; r < ruta.size() - 1; r++) {
								Estacion r1 = ruta.get(r), r2 = ruta.get(r + 1);
								if((a == r1 && b == r2) || (a == r2 && b == r1)) {
									enRuta = true;
									break; //Se sabe que pertenece a la ruta
								}
							}
						}
						g2.setColor(!hayRuta || enRuta ? colorLinea : grisOscuro); //Si hay ruta: matiene el color, si no: gris
						g2.drawLine((int) Math.round(a.getCoordenadas().izq()), (int) Math.round(a.getCoordenadas().dch()), (int) Math.round(b.getCoordenadas().izq()), (int) Math.round(b.getCoordenadas().dch())); //Dibuja la ruta
					}
				}
				
				// ESTACIONES Y ETIQUETAS
				g2.setFont(getFont().deriveFont(11f));
				BasicStroke bordeEstacion = new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
				java.util.List<String> pintadas = new java.util.ArrayList<>(); //Lista de estaciones ya pintadas, para no repetir transbordos

				for (Estacion e : estaciones) {
					String pos = Math.round(e.getCoordenadas().izq()) + "," + Math.round(e.getCoordenadas().dch());
					if(pintadas.contains(pos)) continue; //Si ya se pintó una estación en esa posición, no la repite
					pintadas.add(pos);

					int r = e.getLineas().length > 1 ? 9 : 6; //radio, mayor en transbordos
					boolean enRuta = ruta.contains(e);
					Color relleno = e == origen ? new Color(0x2B8A3E) // origen: verde, destino: rojo, ruta: crema, el resto en blanco
							: e == destino ? new Color(0xC92A2A)
							: enRuta ? new Color(0xFFE8CC) : Color.WHITE;
					if (e == hover) r += 2; //	La estación sobre la que esté el ratón se agranda
					
					int x = (int) (e.getCoordenadas().izq() - r);
					int y = (int) (e.getCoordenadas().dch() - r);
					int tam = r * 2;

					g2.setColor(relleno); //relleno de la estación
					g2.fillOval(x, y, tam, tam);

					g2.setColor(Color.BLACK);
					g2.setStroke(bordeEstacion);
					g2.drawOval(x, y, tam, tam); //borde negro de las estaciones
					
					//Color de las estaciones
					g2.setColor(hayRuta && !enRuta ? new Color(0x777777) : Color.BLACK); //Si las estaciones no forman parte de la ruta: gris claro

					etiquetasEstaciones.Posicion p = etiquetasEstaciones.pos(e); //Comprueba las posiciones de las etiquetas para cada estación
					String etiqueta = p.recto ? e.nombre : e.getNombreE(); //Recto: formato normal, si no, otro
					int ancho = g2.getFontMetrics().stringWidth(etiqueta); //Comprueba el ancho para calcular distancias de alineación

					if(p.recto && p.radianes == 0.0){ //etiquetas rectas
						float xTxt = (float) (e.getCoordenadas().izq() + p.x) - (p.alineadaDer ? ancho : 0);
						float yTxt = (float) (e.getCoordenadas().dch() + p.y);
						g2.drawString(etiqueta, xTxt, yTxt);
					}
					else {
						AffineTransform guardado = g2.getTransform(); //guarda la transformación actual
						g2.translate(e.getCoordenadas().izq() + p.x, e.getCoordenadas().dch() + p.y); //translada el origen
						if (p.radianes != 0.0) g2.rotate(p.radianes); //aplica la rotación
						float xTxt = p.alineadaDer ? -ancho : 0f; //ajusta las coordenadas
						g2.drawString(etiqueta, xTxt, 0f);
						g2.setTransform(guardado); //restaura la transformación original
					}

				}
				g2.dispose();
			}

			/*
			 * Construye la línea que une las estaciones de la lista, en orden
			 */
			private Path2D trazado(List<Estacion> lista) {
			Path2D p = new Path2D.Double();
			boolean primero = true;
			for (Estacion e : lista) {
				if (primero) {
					p.moveTo(e.getCoordenadas().izq(), e.getCoordenadas().dch()); //	Inicio: primera estación
					primero = false;
				} else {
					p.lineTo(e.getCoordenadas().izq(), e.getCoordenadas().dch()); //	El resto de estaciones
				}
			}
			return p;
		}
	}

	/*
	 * VENTANA PRINCIPAL
	 */

	private final Datos datos = new Datos();	//	Modelo: estaciones, líneas y distancias
	
	private final Algoritmo algoritmo;	//	Cálculo de rutas
	private JComboBox<Estacion> cbOrigen = new JComboBox<>();	//	Selector de origen
	private JComboBox<Estacion> cbDestino = new JComboBox<>();	//	Selector de destino
	private final JLabel lblResultado = new JLabel("Seleccione la estación de origen y destino");	//	Barra inferior
	private MapaPanel mapa;
	private boolean actualizando = false;

	public GUI() {
			super("Metro de Monterrey");
			datos.cargar(); //	Carga: estaciones, líneas y coordenadas
			System.out.println("Estaciones cargadas: " + datos.getEstaciones().size());
			Red red = new Red(datos.lineasArray);
			this.algoritmo = new Algoritmo(red);
			mapa = new MapaPanel(datos.getEstaciones(), datos.lineas, datos.colores);
			mapa.setAlSeleccionar(this::alHacerClic); // clicks del mapa
			
			for (Estacion e : datos.getEstaciones()) { // Rellena con todas las estaciones
				cbOrigen.addItem(e);
				cbDestino.addItem(e);
			}
			
			cbOrigen.setSelectedIndex(-1);
			cbDestino.setSelectedIndex(-1);
			
			// Botones de la barra superior
			JButton btnBuscar = new JButton ();
			btnBuscar.addActionListener(e -> buscarRuta());
			btnBuscar.setIcon(icono("/img/Buscar.png", 50));
			estiloBoton(btnBuscar, "Buscar ruta");
			
			JButton btnLimpiar = new JButton();
			btnLimpiar.addActionListener( e-> limpiar());
			btnLimpiar.setIcon(icono("/img/Limpiar.png", 50));
			estiloBoton(btnLimpiar, "Limpiar selección");
			
			JButton btnInvertir = new JButton();
			btnInvertir.setIcon(icono("/img/Invertir.png", 60));
			estiloBoton(btnInvertir, "Invertir origen y destino");
			btnInvertir.setToolTipText("Invertir origen y destino");
			btnInvertir.addActionListener( e-> {              // Invierte el dato guardado en origen y destino y reinicia la búsqueda de ruta
				Object origenAnterior = cbOrigen.getSelectedItem();
				cbOrigen.setSelectedItem(cbDestino.getSelectedItem());
				cbDestino.setSelectedItem(origenAnterior);
				buscarRuta();
				
			});
			
			// Barra superior: de (origen) <--> a (destino) (buscar) (limpiar)
			JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
			barra.add(new JLabel("De:"));
			barra.add(cbOrigen);
			barra.add(btnInvertir);
			barra.add(new JLabel("A:"));
			barra.add(cbDestino);
			barra.add(btnBuscar);
			barra.add(btnLimpiar);
			
			lblResultado.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));;
			
			// Montaje de la ventana: menú, barra superior, mapa en el centro y resultado abajo
			setJMenuBar(crearMenu());
			add(barra, BorderLayout.NORTH);
			add(mapa, BorderLayout.CENTER);
			add(lblResultado, BorderLayout.SOUTH);
			
			setDefaultCloseOperation(EXIT_ON_CLOSE);
			setSize(1050, 650);
			setLocationRelativeTo(null); // Centra la ventana en la panyalla
			
		}

		/*
		 * Carga una imagen del classpath y la escala, si no existe: null 
		 */
		private static ImageIcon icono(String ruta, int tam){
			java.net.URL url = GUI.class.getResource(ruta);
			if(url == null) return null;
			Image original = new ImageIcon(url).getImage();
			int w = original.getWidth(null); // Ancho
			int h = original.getHeight(null); // Alto
			if(w <= 0 || h <= 0) return new ImageIcon(original);

			double escala = Math.min((double) tam / w, (double) tam / h);
			int nuevoW = Math.max(1,(int) Math.round(w*escala));
			int nuevoH = Math.max(1, (int) Math.round(h*escala));

			Image escalada = original.getScaledInstance(nuevoW, nuevoH, Image.SCALE_SMOOTH);
			return new ImageIcon(escalada);
		}

		/*
		 * Define el estilo de los botones
		 */
		private static void estiloBoton(JButton boton, String tooltip){
			boton.setToolTipText(tooltip);
			boton.setBorderPainted(false);
			boton.setContentAreaFilled(false);
			boton.setFocusPainted(false);
			boton.setOpaque(false);
			boton.setMargin(new java.awt.Insets(0, 0, 0, 0));
			boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		}

	/**
	 * Crea un menú en el que están los menús: Archivo, Vista y Ayuda
	 * @return
	 */
	private JMenuBar crearMenu() {
		JMenuBar mb = new JMenuBar();
		
		// ARCHIVO : Salir
		JMenu archivo = new JMenu("Archivo");
		JMenuItem salir = new JMenuItem("Salir");
		salir.addActionListener(e -> dispose());
		archivo.add(salir);

		// VISTA : Acercar, Alejar y Restablecer zoom
		JMenu vista = new JMenu("Vista");
		JMenuItem acercar = new JMenuItem("Acercar");
		acercar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ADD, InputEvent.CTRL_DOWN_MASK));
		acercar.addActionListener(e -> mapa.zoomCentro(1.25));

		JMenuItem alejar = new JMenuItem("Alejar");
		alejar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_SUBTRACT, InputEvent.CTRL_DOWN_MASK));
		alejar.addActionListener(e -> mapa.zoomCentro(0.8));

		JMenuItem restablecer = new JMenuItem("Restablecer vista");
		restablecer.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_0, InputEvent.CTRL_DOWN_MASK));
		restablecer.addActionListener(e -> mapa.ajustarVista());
		vista.add(acercar);
		vista.add(alejar);
		vista.addSeparator();
		vista.add(restablecer);

		// AYUDA : Texto de ayuda
		JMenu ayuda = new JMenu("Ayuda");
		JMenuItem acerca = new JMenuItem("Cómo usar");
		acerca.addActionListener(
				e -> JOptionPane.showMessageDialog(
						this,"Para encontrar la ruta más corta:\n" + "• Click sobre la estación de origen\n" + "• Click sobre la estación destino\n" + "• Reinicie\n"
								+"Desplazamiento sobre el mapa:\n" + "• Rueda del mouse: zoom\n" + "• Sostener y arrastrar: mover el mapa",
						"Ayuda", JOptionPane.INFORMATION_MESSAGE));
		ayuda.add(acerca);

		mb.add(archivo);
		mb.add(vista);
		mb.add(ayuda);
		return mb;
	} // Finiquitao

	/*
	 *	Gestiona los clicks sobre el mapa:
	 *	1º click = origen
	 *	2º click = destino
	 *	3º click = reinicia con nuevo origen
	 */
	private void alHacerClic(Estacion e) {
			if(cbOrigen.getSelectedItem() == null || cbDestino.getSelectedItem() != null) { // si no hay origen, o si ya hay origen y destino: empieza una selección nueva
				actualizando = true;
				cbOrigen.setSelectedItem(e);;
				cbDestino.setSelectedIndex(-1);;
				actualizando = false;
				mapa.setRuta(Collections.emptyList(), e, null);
				lblResultado.setText("Origen: " + e + ". Elige el destino.");
			} else { // Hay origen y falta destino, lo fija y calcula la ruta
				cbDestino.setSelectedItem(e);
				buscarRuta();
				
			}
		}

		/*
		 * Calcula la ruta entre el origen y el destino, la dibuja y muestra el resumen abajo 
		 */
	private void buscarRuta() {
		Estacion o = (Estacion) cbOrigen.getSelectedItem();
		Estacion d = (Estacion) cbDestino.getSelectedItem();
		if (o == null || d == null) {
			lblResultado.setText("Seleccione la estación de origen y destino");
			return;
		}
		
		Viaje viaje = algoritmo.calcularRuta(o,d);

		if (viaje == null) {
			mapa.setRuta(Collections.emptyList(), o, d);
			lblResultado.setText("No se encontró ruta.");
			return;
		}

		List<Estacion> ruta = viaje.getParadas();
		mapa.setRuta(ruta, o, d);

		// RESUMEN 
		StringBuilder sb = new StringBuilder("<html><b>").append(ruta.size() - 1).append(" paradas, "); // Texto en html: "N paradas, M transbordo(s)" y debajo el recorrido con flechas
			
		for (int i = 0; i < ruta.size(); i++) {
			sb.append(ruta.get(i).nombre());
			if (i < ruta.size() - 1)
				sb.append(" → ");

		}
		// TODO: Clacular tiempo en vez de distancia? (Para eso haría falta conocer la velocidad media del metro o la de cada tramo *emoji de calavera* para ser más precisos)
		sb.append("<br>").append( viaje.getDistancia()/1000).append(" km <b>").append(viaje.getDuracion()).append(" mins");

		lblResultado.setText(sb.append("</html").toString());

	}
	/**
	 * Borra el origen y destino volviendo su Index - 1
	 */
	private void limpiar() {
		cbOrigen.setSelectedIndex(-1);
		cbDestino.setSelectedIndex(-1);
		mapa.setRuta(Collections.emptyList(), null, null);
		lblResultado.setText("Seleccione la estación de origen y destino");
	}

	public static void main(String[] args) { // Swing debe crearse en el hilo de eventos (EDT)
		SwingUtilities.invokeLater(() -> new GUI().setVisible(true));

	}

}
