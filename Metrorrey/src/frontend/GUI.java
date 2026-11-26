package frontend;

import javax.swing.*;

import backend.Algoritmo;
import backend.Datos;
import backend.Estacion;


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

/* 
 * Swing => menus, combos y botones
 * Graphics2D => mapa
 */

/*
 * Funciones Implementadas:
 * 		zoom con la rueda, arrastrar click para mover mapa, click en estaciones para elegir origen/destino, ruta con menos paradas resaltada
 */

public class GUI extends JFrame {

	/*
	 * =====================================================0 PANEL DEL MAPA
	 * ======================================================
	 */

	static class MapaPanel extends JPanel {
		private final Collection<Estacion> estaciones;
		private final Map<String, List<Estacion>> lineas;
		private final Map<String, Color> colores;
		

		private double zoom = 1.0, offX = 0, offY = 0;
		private List<Estacion> ruta = Collections.emptyList();
		private Estacion origen, destino, hover;
		private Consumer<Estacion> alSeleccionar = e -> {};

		private Point pressPoint, lastPoint;
		private boolean arrastrando;
		private boolean vistaInicial = false;

		MapaPanel(Collection<Estacion> estaciones, Map<String, List<Estacion>> lineas, Map<String, Color> colores) {
			this.estaciones = estaciones;
			this.lineas = lineas;
			this.colores = colores;
			setBackground(new Color(0xFAFAFA));
			ToolTipManager.sharedInstance().registerComponent(this);

			MouseAdapter ma = new MouseAdapter() {
				@Override
				public void mousePressed(MouseEvent e) {
					pressPoint = lastPoint = e.getPoint();
					arrastrando = false;

				}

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

				@Override
				public void mouseReleased(MouseEvent e) {
					if (!arrastrando) {
						Estacion s = estacionEn(e.getPoint());
						if (s != null)
							alSeleccionar.accept(s);
					}
					arrastrando = false;

				}

				@Override
				public void mouseMoved(MouseEvent e) {
					Estacion s = estacionEn(e.getPoint());
					if (s != hover) {
						hover = s;
						setToolTipText(s == null ? null : s.nombre + " (" + String.join(", ", s.lineas) + ")");
						setCursor(Cursor.getPredefinedCursor(s == null ? Cursor.DEFAULT_CURSOR : Cursor.HAND_CURSOR));
						repaint();

					}
				}

				@Override
				public void mouseWheelMoved(MouseWheelEvent e) {
					double factor = e.getWheelRotation() < 0 ? 1.1 : 1 / 1.1;
					zoomEn(e.getX(), e.getY(), factor);
				}
			};

			addMouseListener(ma);
			addMouseMotionListener(ma);
			addMouseWheelListener(ma);

			addComponentListener(new ComponentAdapter() {

				@Override
				public void componentResized(ComponentEvent e) {
					if (!vistaInicial && getWidth() > 0) {
						ajustarVista();
						vistaInicial = true;

					}
				}
			});
		}

		void setAlSeleccionar(Consumer<Estacion> c) { this.alSeleccionar = c; }
		
		void setRuta(List<Estacion> ruta, Estacion origen, Estacion destino) {
			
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
			double nuevo = Math.max(0.3, Math.min(6.0, zoom * factor));
			double f = nuevo / zoom;
			offX = sx - (sx - offX) * f;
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
			double minX = Double.MAX_VALUE, minY = Double.MAX_VALUE, maxX = -minX, maxY = -minY;
			for (Estacion e : estaciones) {
				minX = Math.min(minX, e.x);
				maxX = Math.max(maxX, e.x);
				minY = Math.min(minY, e.y);
				maxY = Math.max(maxY, e.y);
			}

			double margen = 90;
			double w = maxX - minX + margen * 2, h = maxY - minY + margen * 2;
			zoom = Math.min(getWidth() / w, getHeight() / h);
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
			double wx = (p.x - offX) / zoom, wy = (p.y - offY) / zoom;
			Estacion mejor = null;
			double mejorD = 12; // Este es el radio de detección en unidades del mapa
			for (Estacion e : estaciones) {
				double d = Math.hypot(e.x - wx, e.y - wy);
				if (d < mejorD) {
					mejorD = d;
					mejor = e;

				}
			}
			return mejor;
		}

		@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
				g2.translate(offX, offY);
				g2.scale(zoom, zoom);
				
				
				// LINEAS
				
				for (var entry : lineas.entrySet()) {
					g2.setColor(colores.get(entry.getKey()));
					g2.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
					g2.draw(trazado(entry.getValue()));
					
				}
				
				// RUTA RESALTADA
				if (ruta.size() > 1) {
					g2.setColor(new Color(0xE8590C));
					g2.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
					g2.draw(trazado(ruta));
					
				}
				
				// ESTACIONES Y ETIQUETAS
				
				g2.setFont(getFont().deriveFont(10f));
				for (Estacion e : estaciones) {
					int r = e.lineas.size() > 1 ? 9 : 6;
					boolean enRuta = ruta.contains(e);
					Color relleno = e == origen ? new Color(0x2B8A3E)
							: e == destino ? new Color(0xC92A2A)
							: enRuta ? new Color(0xFFE8CC) : Color.WHITE;
					
					if (e == hover) r += 2;
					g2.setColor(relleno);;
					g2.fillOval((int) (e.x - r), (int) (e.y - r), r * 2, r * 2);
					g2.setColor(new Color(0x333333));
					g2.setColor(Color.BLACK);
					if(e.lineas.contains("L2") && !e.lineas.contains("L1")) {
						g2.drawString(e.nombre,  (float) (e.x + 14), (float) (e.y + 4));
					} else {
						AffineTransform guardado = g2.getTransform();
						g2.translate(e.x - 2,  e.y + 16);;
						g2.rotate(Math.PI / 4);;
						g2.drawString(e.getNombreE(), 0, 0);
						g2.setTransform(guardado);
					
					}
				}
				g2.dispose();
				
			}

		private Path2D trazado(List<Estacion> lista) {
			Path2D p = new Path2D.Double();
			boolean primero = true;
			for (Estacion e : lista) {
				if (primero) {
					p.moveTo(e.x, e.y);
					primero = false;
				} else {
					p.lineTo(e.x, e.y);

				}
			}
			return p;

		}
	}

	/*
	 * ======================================================== VENTANA PRINCIPAL
	 * ========================================================
	 */

	private final Datos datos = new Datos();
	private final Algoritmo algoritmo = new Algoritmo(datos);
	private JComboBox<Estacion> cbOrigen = new JComboBox<>();
	private JComboBox<Estacion> cbDestino = new JComboBox<>();
	private final JLabel lblResultado = new JLabel("Seleccione la estación de origen y destino");
	private MapaPanel mapa;
	private boolean actualizando = false;

	public GUI() {
			super("Metro de Monterrey");
			datos.cargar();
			
			
			
			mapa = new MapaPanel(datos.getEstaciones(), datos.lineas, datos.colores);
			mapa.setAlSeleccionar(this::alHacerClic);
			
			for (Estacion e : datos.getEstaciones()) {
				cbOrigen.addItem(e);
				cbDestino.addItem(e);
			}
			
			cbOrigen.setSelectedIndex(-1);
			cbDestino.setSelectedIndex(-1);
			
			JButton btnBuscar = new JButton ("Buscar ruta");
			btnBuscar.addActionListener(e -> buscarRuta());
			
			JButton btnLimpiar = new JButton("Limpiar");
			btnLimpiar.addActionListener( e-> limpiar());
			
			JButton btnInvertir = new JButton("⇄");
			btnInvertir.setToolTipText("INvertir origen y destino");
			btnInvertir.addActionListener( e-> {              // Invierte el dato guardado en origen y destino y reinicia la búsqueda de ruta
				Object origenAnterior = cbOrigen.getSelectedItem();
				cbOrigen.setSelectedItem(cbDestino.getSelectedItem());
				cbDestino.setSelectedItem(origenAnterior);
				buscarRuta();
				
			});
			
			JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
			barra.add(new JLabel("De:"));
			barra.add(cbOrigen);
			barra.add(btnInvertir);
			barra.add(new JLabel("A:"));
			barra.add(cbDestino);
			barra.add(btnBuscar);
			barra.add(btnLimpiar);
			
			lblResultado.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));;
			
			setJMenuBar(crearMenu());
			add(barra, BorderLayout.NORTH);
			add(mapa, BorderLayout.CENTER);
			add(lblResultado, BorderLayout.SOUTH);
			
			setDefaultCloseOperation(EXIT_ON_CLOSE);
			setSize(1050, 650);
			setLocationRelativeTo(null);
			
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

	// 1º click = origen, 2º click = destino, 3º Click reinicia con nuevo origen. 
	private void alHacerClic(Estacion e) {
			if(cbOrigen.getSelectedItem() == null || cbDestino.getSelectedItem() != null) {
				actualizando = true;
				cbOrigen.setSelectedItem(e);;
				cbDestino.setSelectedIndex(-1);;
				actualizando = false;
				mapa.setRuta(Collections.emptyList(), e, null);
				lblResultado.setText("Origen: " + e + ". Elige el destino.");
			} else {
				cbDestino.setSelectedItem(e);
				buscarRuta();
				
			}
		}

	private void buscarRuta() {
		Estacion o = (Estacion) cbOrigen.getSelectedItem();
		Estacion d = (Estacion) cbDestino.getSelectedItem();
		if (o == null || d == null) {
			lblResultado.setText("Seleccione la estación de origen y destino");
			return;
		}
		List<Estacion> ruta = algoritmo.calcularRuta(o, d);
		mapa.setRuta(ruta, o, d);
		if (ruta.isEmpty()) {
			lblResultado.setText("No se encontró ruta.");
			return;
		}

		StringBuilder sb = new StringBuilder("<html><b>").append(ruta.size() - 1).append(" paradas, ")
				.append(algoritmo.contarTrasbordos(ruta)).append(" transbordo(s)</b><br>");
		for (int i = 0; i < ruta.size(); i++) {
			sb.append(ruta.get(i));
			if (i < ruta.size() - 1)
				sb.append(" → ");

		}

		lblResultado.setText(sb.append("</html").toString());

	}
	/**
	 * Borra el origen y destino volviendo su Index -1
	 */
	private void limpiar() {
		cbOrigen.setSelectedIndex(-1);
		cbDestino.setSelectedIndex(-1);
		mapa.setRuta(Collections.emptyList(), null, null);
		lblResultado.setText("Seleccione la estación de origen y destino");
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new GUI().setVisible(true));

	}

}
