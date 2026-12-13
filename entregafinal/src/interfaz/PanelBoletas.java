package interfaz;

import modelo.Boleta;
import servicio.TaquillaService;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

/**
 * PanelBoletas — tabla con todas las boletas vendidas.
 * Demuestra catálogo polimórfico: llama b.calcularPrecio() sin saber el tipo.
 */
public class PanelBoletas extends JPanel {

    private TaquillaService srv;

    public PanelBoletas(TaquillaService srv) {
        this.srv = srv;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construirUI();
    }

    private void construirUI() {
        String[] cols = {"#", "Tipo", "Pelicula", "Asiento", "Cliente", "Precio"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        double total = 0;
        for (Boleta b : srv.getBoletas()) {
            // calcularPrecio() es polimórfico — no hay instanceof aqui
            double precio = b.calcularPrecio();
            total += precio;
            modelo.addRow(new Object[]{
                b.getNumero(),
                b.getTipo(),
                b.getFuncion().getPelicula().getTitulo(),
                b.getAsiento(),
                b.getCliente().getNombre(),
                String.format("$%,.0f", precio)
            });
        }

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        JLabel totalLabel = new JLabel(
            String.format("  Total recaudado: $%,.0f   |   Boletas vendidas: %d",
                total, srv.getNumBoletas()),
            SwingConstants.LEFT);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(6, 4, 6, 4));

        add(new JLabel("  Boletas vendidas"), BorderLayout.NORTH);
        add(new JScrollPane(tabla),           BorderLayout.CENTER);
        add(totalLabel,                       BorderLayout.SOUTH);
    }
}
