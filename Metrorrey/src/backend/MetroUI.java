package backend;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

class MetroUI {
    final redMetro red = new redMetro();
    final List<linea> lineas = red.getLineas();
    final Map<String, estacion> estaciones = new TreeMap<>();
    final List<estacion> recorrido = new ArrayList<>();
    final JComboBox<String> origen = new JComboBox<>(), destino = new JComboBox<>();
    final JTextArea detalle = new JTextArea();
    final Mapa mapa = new Mapa();
    final Color tinta = new Color(0x152D38);
    final Color[] colores = {new Color(0xDEAC12), new Color(0x218255), new Color(0xCA4240)};
    final JButton calcular = new JButton("Calcular ruta");
    final javax.swing.Timer animacion = new javax.swing.Timer(28, e -> avanzar());
    double progreso;

    MetroUI() {
        for (linea l : lineas)
            for (estacion e : l.getEstaciones()) estaciones.put(e.getNombreE(), e);
        for (String nombre : estaciones.keySet()) {
            origen.addItem(nombre);
            destino.addItem(nombre);
        }
        origen.setSelectedIndex(-1);
        destino.setSelectedIndex(-1);
        origen.addActionListener(e -> invalidar());
        destino.addActionListener(e -> invalidar());
        calcular.addActionListener(e -> buscar());
        detalle.setEditable(false);
        detalle.setLineWrap(true);
        detalle.setWrapStyleWord(true);
        detalle.setFont(new Font("Dialog", Font.PLAIN, 14));
        detalle.setBorder(new EmptyBorder(12, 12, 12, 12));
        invalidar();
    }

    void abrir() {
        JFrame f = new JFrame("Metrorrey · Planificador de rutas");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel lado = new JPanel();
        lado.setLayout(new BoxLayout(lado, BoxLayout.Y_AXIS));
        lado.setBackground(Color.WHITE);
        lado.setBorder(new EmptyBorder(22, 18, 16, 18));
        JLabel titulo = new JLabel("Metrorrey");
        titulo.setFont(new Font("Dialog", Font.BOLD, 28));
        titulo.setForeground(tinta);
        JButton limpiar = new JButton("Limpiar");
        limpiar.addActionListener(e -> { origen.setSelectedIndex(-1); destino.setSelectedIndex(-1); mapa.ajustar(); });
        for (JComponent c : new JComponent[]{titulo, new JLabel("Origen"), origen, new JLabel("Destino"), destino, calcular, limpiar}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
            c.setMaximumSize(new Dimension(Integer.MAX_VALUE, c.getPreferredSize().height));
            lado.add(c);
            lado.add(Box.createVerticalStrut(10));
        }
        JScrollPane scroll = new JScrollPane(detalle);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        lado.add(scroll);
        lado.setPreferredSize(new Dimension(267, 500));
        f.add(lado, BorderLayout.WEST);
        JPanel centro = new JPanel(new BorderLayout());
        JPanel leyenda = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 8));
        for (int i = 0; i < colores.length; i++) {
            JLabel chip = new JLabel("●  Línea " + (i + 1));
            chip.setForeground(colores[i].darker());
            leyenda.add(chip);
        }
        JButton ajustar = new JButton("Ajustar mapa");
        ajustar.addActionListener(e -> mapa.ajustar());
        leyenda.add(ajustar);
        centro.add(leyenda, BorderLayout.NORTH);
        centro.add(mapa);
        f.add(centro);
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        f.setSize(Math.min(1480, pantalla.width - 35), Math.min(890, pantalla.height - 70));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    void invalidar() {
        animacion.stop();
        recorrido.clear();
        progreso = 0;
        calcular.setEnabled(origen.getSelectedIndex() >= 0 && destino.getSelectedIndex() >= 0);
        detalle.setText("Elige origen y destino en las listas o pulsando las estaciones del mapa.\n\nAmplía con la rueda y arrastra para mover el plano.");
        mapa.repaint();
    }

    void elegir(estacion e) {
        if (origen.getSelectedIndex() < 0 || destino.getSelectedIndex() >= 0) {
            destino.setSelectedIndex(-1);
            origen.setSelectedItem(e.getNombreE());
        } else destino.setSelectedItem(e.getNombreE());
    }

    void buscar() {
        invalidar();
        estacion a = estaciones.get(origen.getSelectedItem()), b = estaciones.get(destino.getSelectedItem());
        viaje v = new aEstrella(red).buscar(a, b);
        if (v == null) { detalle.setText("No se ha encontrado un trayecto."); return; }
        if (a == b) { detalle.setText("Ya estás en tu destino.\n0 m · 0 paradas"); return; }
        List<nEstrella> pasos = v.getCamino();
        StringBuilder instrucciones = new StringBuilder();
        int cambios = 0;
        for (nEstrella paso : pasos) {
            boolean cambio = !recorrido.isEmpty() && recorrido.get(recorrido.size()-1) == paso.estacion;
            if (cambio) cambios++;
            if (recorrido.isEmpty() || cambio) {
                instrucciones.append(cambio ? "\nTransbordo a " : "Toma la ").append(paso.lineaActual.getLinea().replace("Linea", "línea"))
                    .append(" en ").append(paso.estacion.getNombreE()).append(".\n");
            }
            if (!cambio) {
                if (!recorrido.isEmpty()) instrucciones.append("  · ").append(paso.estacion.getNombreE()).append("\n");
                recorrido.add(paso.estacion);
            }
        }
        detalle.setText(String.format(Locale.forLanguageTag("es-ES"), "%.2f km · %d paradas\nTransbordos: %d\n\n%s",
            v.getDistancia()/1000, recorrido.size()-1, cambios, instrucciones));
        detalle.setCaretPosition(0);
        animacion.start();
        mapa.repaint();
    }

    void avanzar() {
        progreso = Math.min(recorrido.size()-1, progreso + .10);
        if (progreso >= recorrido.size()-1) animacion.stop();
        mapa.repaint();
    }

    class Mapa extends JPanel {
        final Map<estacion, Point> puntos = new LinkedHashMap<>();
        final AffineTransform vista = new AffineTransform();
        double zoom = 1, dx, dy;
        Point inicio, anterior;
        boolean arrastrando;
        Mapa() {
            setBackground(new Color(0xF8FAF9));
            List<estacion> base = lineas.get(0).getEstaciones();
            for (int i=0; i<base.size(); i++) puntos.put(base.get(i), new Point(45+58*i, 410));
            List<estacion> verde = lineas.get(1).getEstaciones();
            int x = puntos.get(verde.get(8)).x;
            for (int i=0; i<8; i++) puntos.put(verde.get(i), new Point(x, 42+46*i));
            for (int i=9; i<verde.size(); i++) puntos.put(verde.get(i), new Point(x, 526+(i-9)*49));
            List<estacion> roja = lineas.get(2).getEstaciones();
            x = puntos.get(roja.get(5)).x;
            for (int i=0; i<5; i++) puntos.put(roja.get(i), new Point(x, 80+66*i));
            puntos.put(roja.get(6), new Point(x, 528));
            puntos.put(roja.get(7), new Point(x, 605));
            MouseAdapter raton = new MouseAdapter() {
                public void mousePressed(MouseEvent e) { inicio = anterior = e.getPoint(); arrastrando = false; }
                public void mouseDragged(MouseEvent e) {
                    if (inicio.distance(e.getPoint()) > 3) arrastrando = true;
                    if (arrastrando) { dx += e.getX()-anterior.x; dy += e.getY()-anterior.y; }
                    anterior = e.getPoint(); repaint();
                }
                public void mouseReleased(MouseEvent e) {
                    if (arrastrando) return;
                    for (Map.Entry<estacion, Point> p : puntos.entrySet())
                        if (vista.transform(p.getValue(), null).distance(e.getPoint()) < 10) { elegir(p.getKey()); break; }
                }
                public void mouseWheelMoved(MouseWheelEvent e) {
                    double nuevo = Math.max(.65, Math.min(5, zoom * Math.pow(1.15,-e.getPreciseWheelRotation())));
                    double ratio = nuevo / zoom;
                    dx = (dx-e.getX()+getWidth()/2.0)*ratio+e.getX()-getWidth()/2.0;
                    dy = (dy-e.getY()+getHeight()/2.0)*ratio+e.getY()-getHeight()/2.0;
                    zoom = nuevo; repaint();
                }
            };
            addMouseListener(raton); addMouseMotionListener(raton); addMouseWheelListener(raton);
        }
        void ajustar() { zoom=1; dx=dy=0; repaint(); }
        void tramo(Graphics2D g, estacion a, estacion b) { g.draw(new Line2D.Double(puntos.get(a), puntos.get(b))); }
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            double escala = Math.min(getWidth()/1190.0, getHeight()/730.0)*zoom;
            vista.setToTranslation(getWidth()/2.0+dx, getHeight()/2.0+dy);
            vista.scale(escala, escala); vista.translate(-595,-365);
            g.transform(vista);
            for (int j=0; j<lineas.size(); j++) {
                g.setColor(colores[j]); g.setStroke(new BasicStroke(7, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                List<estacion> paradas = lineas.get(j).getEstaciones();
                for (int i=1; i<paradas.size(); i++) tramo(g, paradas.get(i-1), paradas.get(i));
            }
            g.setColor(new Color(0x234CB2)); g.setStroke(new BasicStroke(3));
            for (int i=1; i<recorrido.size(); i++) tramo(g, recorrido.get(i-1), recorrido.get(i));
            for (Map.Entry<estacion, Point> entrada : puntos.entrySet()) {
                estacion e = entrada.getKey(); Point p = entrada.getValue();
                String nombre = e.getNombreE();
                int r = e.esTransbordo() ? 8 : 5;
                boolean salida = nombre.equals(origen.getSelectedItem()), llegada = nombre.equals(destino.getSelectedItem());
                if (salida || llegada) r = 10;
                g.setColor(salida ? new Color(0x125BB6) : llegada ? new Color(0x982565) : Color.WHITE);
                g.fillOval(p.x-r,p.y-r,2*r,2*r); g.setColor(tinta); g.setStroke(new BasicStroke(2));
                g.drawOval(p.x-r,p.y-r,2*r,2*r);
                g.setFont(new Font("Dialog", (e.esTransbordo() || salida || llegada) ? Font.BOLD : Font.PLAIN, 14));
                Graphics2D label = (Graphics2D) g.create();
                if (p.y==410) {
                    label.translate(p.x+3,p.y+18); label.rotate(Math.PI/4); label.drawString(nombre,0,0);
                } else {
                    boolean izquierda = lineas.get(1).getEstaciones().contains(e);
                    label.drawString(nombre, izquierda ? p.x-13-label.getFontMetrics().stringWidth(nombre) : p.x+13, p.y+5);
                }
                label.dispose();
            }
            if (animacion.isRunning() && recorrido.size()>1) {
                int i = Math.min((int)progreso, recorrido.size()-2);
                Point a=puntos.get(recorrido.get(i)), b=puntos.get(recorrido.get(i+1));
                double t=progreso-i;
                g.setColor(new Color(0x234CB2));
                g.fillOval((int)(a.x+(b.x-a.x)*t)-6,(int)(a.y+(b.y-a.y)*t)-6,12,12);
            }
            g.dispose();
        }
    }
}
