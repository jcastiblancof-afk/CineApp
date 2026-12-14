package interfaz;

import servicio.TaquillaService;
import persistencia.Archivos;

import javax.swing.*;
import java.awt.*;

/**
 * VentanaPrincipal — ventana raiz con pestanas, estilo oscuro moderno.
 * Solo llama a los servicios; no contiene logica de negocio.
 */
public class VentanaPrincipal extends JFrame {

    private TaquillaService srv;
    private JTabbedPane     tabs;

    public VentanaPrincipal(TaquillaService srv) {
        this.srv = srv;

        setTitle("CINEX — Sistema de Taquilla");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1060, 720);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(960, 640));

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                Archivos.guardar(srv);
                System.exit(0);
            }
        });

        construirUI();
    }

    private void construirUI() {
        getContentPane().setBackground(Tema.FONDO);
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(construirHeader(), BorderLayout.NORTH);

        // ── Pestanas ──────────────────────────────────────────────────────────
        tabs = new JTabbedPane();
        tabs.setFont(Tema.FUENTE_NORMAL);
        tabs.setBackground(Tema.FONDO);
        tabs.setForeground(Tema.TEXTO);
        tabs.setBorder(BorderFactory.createEmptyBorder(8, 16, 16, 16));

        tabs.addTab("  Cartelera  ",     new PanelCartelera(srv));
        tabs.addTab("  Vender Boleta  ", new PanelVenta(srv, this));
        tabs.addTab("  Sala  ",          new PanelSala(srv));
        tabs.addTab("  Boletas  ",       new PanelBoletas(srv));
        tabs.addTab("  Resumen  ",       new PanelResumen(srv));

        // Transicion suave al cambiar de pestana: el panel seleccionado
        // hace un breve "slide + fade" reconstruyendose.
        tabs.addChangeListener(e -> animarCambioPestana());

        getContentPane().add(tabs, BorderLayout.CENTER);
    }

    /** Cabecera estilo landing: logo + badge verde. */
    private JPanel construirHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Tema.FONDO);
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 10, 24));

        // Izquierda: logo
        JPanel izq = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        izq.setOpaque(false);

        JLabel logoIcon = new JLabel("\u25C9");  // circulo
        logoIcon.setFont(new Font("SansSerif", Font.BOLD, 22));
        logoIcon.setForeground(Tema.VERDE);

        JLabel logoText = new JLabel("CINEX");
        logoText.setFont(new Font("SansSerif", Font.BOLD, 22));
        logoText.setForeground(Tema.TEXTO);

        izq.add(logoIcon);
        izq.add(logoText);

        // Centro: tagline estilo landing
        JLabel tagline = new JLabel("Tu taquilla, bajo control");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tagline.setForeground(Tema.TEXTO_GRIS);
        tagline.setHorizontalAlignment(SwingConstants.CENTER);

        // Derecha: badge verde con punto que late (pulso)
        JPanel der = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        der.setOpaque(false);
        JLabel badge = new JLabel("  \u25CF  Sistema activo  ");
        badge.setFont(new Font("SansSerif", Font.BOLD, 11));
        badge.setForeground(Tema.VERDE);
        badge.setOpaque(true);
        badge.setBackground(Tema.VERDE_SUAVE);
        badge.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        der.add(badge);

        // Pulso del badge: el verde del punto late suavemente
        final double[] fase = {0};
        new javax.swing.Timer(60, e -> {
            fase[0] += 0.15;
            double t = 0.5 + 0.5 * Math.sin(fase[0]);
            badge.setForeground(Anim.mezclar(Tema.VERDE_OSCURO, Tema.VERDE, t));
        }).start();

        header.add(izq,     BorderLayout.WEST);
        header.add(tagline, BorderLayout.CENTER);
        header.add(der,     BorderLayout.EAST);

        // Linea separadora verde
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Tema.FONDO);
        wrapper.add(header, BorderLayout.CENTER);
        JPanel linea = new JPanel();
        linea.setBackground(Tema.BORDE);
        linea.setPreferredSize(new Dimension(0, 1));
        wrapper.add(linea, BorderLayout.SOUTH);

        return wrapper;
    }

    /** Refresca las pestanas dependientes tras una venta. */
    public void refrescar() {
        int idx = tabs.getSelectedIndex();
        tabs.setComponentAt(0, new PanelCartelera(srv));
        tabs.setComponentAt(2, new PanelSala(srv));
        tabs.setComponentAt(3, new PanelBoletas(srv));
        tabs.setComponentAt(4, new PanelResumen(srv));
        tabs.setSelectedIndex(idx);
    }

    /**
     * Al cambiar de pestana, el panel que se muestra "revive" sus animaciones:
     * el Resumen vuelve a contar desde 0 y la Sala se redibuja. Esto da la
     * sensacion de transicion animada entre pestanas.
     */
    private boolean animando = false;
    private void animarCambioPestana() {
        if (animando) return;   // evita recursion al reconstruir
        int idx = tabs.getSelectedIndex();
        if (idx == 4) {               // Resumen: re-anima los count-up
            animando = true;
            tabs.setComponentAt(4, new PanelResumen(srv));
            tabs.setSelectedIndex(4);
            animando = false;
        }
    }
}
