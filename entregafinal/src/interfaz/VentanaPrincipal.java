package interfaz;

import servicio.TaquillaService;
import persistencia.Archivos;

import javax.swing.*;
import java.awt.*;

/**
 * VentanaPrincipal — ventana raiz con pestanas.
 * Solo llama a los servicios; no contiene logica de negocio.
 */
public class VentanaPrincipal extends JFrame {

    private TaquillaService srv;

    public VentanaPrincipal(TaquillaService srv) {
        this.srv = srv;

        setTitle("CINEX — Sistema de Taquilla");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 600));

        // Guardar al cerrar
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
        // Cabecera
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        header.setBackground(new Color(20, 20, 40));
        JLabel titulo = new JLabel("🎬  CINEX");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        JLabel subtitulo = new JLabel("Sistema de Taquilla");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(180, 180, 200));
        header.add(titulo);
        header.add(subtitulo);

        // Pestanas
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 13));

        tabs.addTab("🎦 Cartelera",   new PanelCartelera(srv));
        tabs.addTab("🎟 Vender Boleta", new PanelVenta(srv, tabs));
        tabs.addTab("💺 Sala",         new PanelSala(srv));
        tabs.addTab("📋 Boletas",      new PanelBoletas(srv));
        tabs.addTab("📊 Resumen",      new PanelResumen(srv));

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(tabs,   BorderLayout.CENTER);
    }

    /** Refresca todas las pestanas (tras una venta). */
    public void refrescar() {
        // Reemplazar pestanas con instancias frescas
        JTabbedPane tabs = (JTabbedPane)
                ((BorderLayout) getContentPane().getLayout())
                .getLayoutComponent(BorderLayout.CENTER);
        int idx = tabs.getSelectedIndex();

        tabs.setComponentAt(0, new PanelCartelera(srv));
        tabs.setComponentAt(2, new PanelSala(srv));
        tabs.setComponentAt(3, new PanelBoletas(srv));
        tabs.setComponentAt(4, new PanelResumen(srv));
        tabs.setSelectedIndex(idx);
    }
}
