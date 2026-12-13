package interfaz;

import servicio.TaquillaService;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * PanelResumen — dashboard con los numeros del dia.
 * Usa el HashMap<String,Integer> ventasPorTipo del servicio.
 */
public class PanelResumen extends JPanel {

    private TaquillaService srv;

    public PanelResumen(TaquillaService srv) {
        this.srv = srv;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        construirUI();
    }

    private void construirUI() {
        JPanel cards = new JPanel(new GridLayout(2, 3, 12, 12));

        // Tarjetas de resumen
        double total   = srv.getTotalRecaudado();
        int    boletas = srv.getNumBoletas();
        double prom    = boletas > 0 ? total / boletas : 0;
        int    libres  = srv.contarAsientosLibres();

        cards.add(tarjeta("💰 Total recaudado",
                String.format("$%,.0f", total), new Color(39, 174, 96)));
        cards.add(tarjeta("🎟 Boletas vendidas",
                String.valueOf(boletas), new Color(41, 128, 185)));
        cards.add(tarjeta("📈 Ticket promedio",
                String.format("$%,.0f", prom), new Color(142, 68, 173)));
        cards.add(tarjeta("💺 Asientos libres",
                String.valueOf(libres), new Color(230, 126, 34)));

        // Desglose por tipo (HashMap)
        StringBuilder desglose = new StringBuilder("Ventas por tipo:\n");
        Map<String, Integer> mapa = srv.getVentasPorTipo();
        // Ordenar con lambda
        mapa.entrySet().stream()
            .sorted((a, b) -> b.getValue() - a.getValue())
            .forEach(e -> desglose
                .append("  ").append(e.getKey())
                .append(": ").append(e.getValue()).append(" boletas\n"));

        JTextArea txtDesglose = new JTextArea(desglose.toString());
        txtDesglose.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtDesglose.setEditable(false);
        txtDesglose.setBackground(getBackground());

        cards.add(new JScrollPane(txtDesglose));

        // Recaudado por tipo (segundo HashMap)
        StringBuilder rec = new StringBuilder("Recaudado por tipo:\n");
        srv.getRecaudadoPorTipo().entrySet().stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .forEach(e -> rec
                .append("  ").append(e.getKey())
                .append(": $").append(String.format("%,.0f", e.getValue())).append("\n"));

        JTextArea txtRec = new JTextArea(rec.toString());
        txtRec.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtRec.setEditable(false);
        txtRec.setBackground(getBackground());
        cards.add(new JScrollPane(txtRec));

        JLabel titulo = new JLabel("  📊  Resumen del dia — CINEX");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));

        add(titulo, BorderLayout.NORTH);
        add(cards,  BorderLayout.CENTER);
    }

    private JPanel tarjeta(String etiqueta, String valor, Color color) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(color);
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel lVal = new JLabel(valor, SwingConstants.CENTER);
        lVal.setFont(new Font("SansSerif", Font.BOLD, 26));
        lVal.setForeground(Color.WHITE);

        JLabel lEtiq = new JLabel(etiqueta, SwingConstants.CENTER);
        lEtiq.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lEtiq.setForeground(new Color(220, 220, 220));

        p.add(lVal,   BorderLayout.CENTER);
        p.add(lEtiq,  BorderLayout.SOUTH);
        return p;
    }
}
