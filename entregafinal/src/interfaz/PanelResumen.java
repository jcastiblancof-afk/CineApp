package interfaz;

import servicio.TaquillaService;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * PanelResumen — dashboard con tarjetas (estilo oscuro).
 * Usa los HashMap del servicio para el desglose.
 */
public class PanelResumen extends JPanel {

    private TaquillaService srv;

    public PanelResumen(TaquillaService srv) {
        this.srv = srv;
        setBackground(Tema.FONDO);
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        construirUI();
    }

    private void construirUI() {
        // ── Hero ──────────────────────────────────────────────────────────────
        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBackground(Tema.FONDO);
        JLabel badge = new JLabel("\u25CF  Reporte del dia");
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));
        badge.setForeground(Tema.VERDE);
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel titulo = new JLabel("Resumen de operacion");
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        hero.add(badge);
        hero.add(Box.createVerticalStrut(4));
        hero.add(titulo);

        // ── Tarjetas ──────────────────────────────────────────────────────────
        double total   = srv.getTotalRecaudado();
        int    boletas = srv.getNumBoletas();
        double prom    = boletas > 0 ? total / boletas : 0;
        int    libres  = srv.contarAsientosLibres();

        JPanel fila = new JPanel(new GridLayout(1, 4, 14, 0));
        fila.setBackground(Tema.FONDO);
        // Tarjetas con numeros que suben animadamente (count-up)
        fila.add(tarjetaDinero("Total recaudado", total));
        fila.add(tarjetaNumero("Boletas vendidas", boletas));
        fila.add(tarjetaDinero("Ticket promedio", prom));
        fila.add(tarjetaNumero("Asientos libres", libres));

        // ── Desgloses ──────────────────────────────────────────────────────────
        JPanel desgloses = new JPanel(new GridLayout(1, 2, 14, 0));
        desgloses.setBackground(Tema.FONDO);

        StringBuilder porTipo = new StringBuilder();
        Map<String, Integer> mapa = srv.getVentasPorTipo();
        if (mapa.isEmpty()) porTipo.append("  (Sin ventas aun)\n");
        mapa.entrySet().stream()
            .sorted((a, b) -> b.getValue() - a.getValue())
            .forEach(e -> porTipo
                .append("  ").append(e.getKey()).append("  ·  ")
                .append(e.getValue()).append(" boletas\n"));
        desgloses.add(panelTexto("Ventas por tipo", porTipo.toString()));

        StringBuilder rec = new StringBuilder();
        if (srv.getRecaudadoPorTipo().isEmpty()) rec.append("  (Sin ventas aun)\n");
        srv.getRecaudadoPorTipo().entrySet().stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .forEach(e -> rec
                .append("  ").append(e.getKey()).append("  ·  $")
                .append(String.format("%,.0f", e.getValue())).append("\n"));
        desgloses.add(panelTexto("Recaudado por tipo", rec.toString()));

        // ── Layout ──────────────────────────────────────────────────────────────
        JPanel centro = new JPanel(new BorderLayout(0, 16));
        centro.setBackground(Tema.FONDO);
        centro.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        centro.add(fila,      BorderLayout.NORTH);
        centro.add(desgloses, BorderLayout.CENTER);

        add(hero,   BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }

    /** Tarjeta base con etiqueta; el valor lo anima quien la crea. */
    private JPanel baseTarjeta(String etiqueta, JLabel lVal) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Tema.FONDO_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));

        lVal.setFont(Tema.FUENTE_GRANDE);
        lVal.setForeground(Tema.VERDE);
        lVal.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lEtiq = new JLabel(etiqueta);
        lEtiq.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lEtiq.setForeground(Tema.TEXTO_GRIS);
        lEtiq.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(lVal);
        p.add(Box.createVerticalStrut(6));
        p.add(lEtiq);
        return p;
    }

    /** Tarjeta cuyo numero entero sube de 0 al valor (animacion count-up). */
    private JPanel tarjetaNumero(String etiqueta, int valor) {
        JLabel lVal = new JLabel("0");
        JPanel p = baseTarjeta(etiqueta, lVal);
        Anim.countUp(valor, 900, v -> lVal.setText(String.valueOf(v)));
        return p;
    }

    /** Tarjeta de dinero que sube de $0 al valor (animacion count-up). */
    private JPanel tarjetaDinero(String etiqueta, double valor) {
        JLabel lVal = new JLabel("$0");
        JPanel p = baseTarjeta(etiqueta, lVal);
        Anim.countUpDouble(valor, 900, v -> lVal.setText(String.format("$%,.0f", v)));
        return p;
    }

    private JPanel panelTexto(String titulo, String contenido) {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setBackground(Tema.FONDO_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        JLabel lt = new JLabel(titulo);
        lt.setFont(Tema.FUENTE_SUBTIT);
        lt.setForeground(Tema.TEXTO);

        JTextArea ta = new JTextArea(contenido);
        ta.setFont(Tema.FUENTE_MONO);
        ta.setForeground(Tema.TEXTO_GRIS);
        ta.setBackground(Tema.FONDO_CARD);
        ta.setEditable(false);

        p.add(lt, BorderLayout.NORTH);
        p.add(ta, BorderLayout.CENTER);
        return p;
    }
}
