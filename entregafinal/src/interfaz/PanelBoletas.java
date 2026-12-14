package interfaz;

import modelo.Boleta;
import servicio.TaquillaService;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

/**
 * PanelBoletas — tabla con todas las boletas vendidas (estilo oscuro).
 * Catálogo polimórfico: llama b.calcularPrecio() sin saber el tipo.
 */
public class PanelBoletas extends JPanel {

    private TaquillaService srv;

    public PanelBoletas(TaquillaService srv) {
        this.srv = srv;
        setBackground(Tema.FONDO);
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        construirUI();
    }

    private void construirUI() {
        JLabel titulo = new JLabel("Boletas vendidas");
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);

        String[] cols = {"#", "Tipo", "Pelicula", "Asiento", "Cliente", "Precio"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };

        double total = 0;
        for (Boleta b : srv.getBoletas()) {
            double precio = b.calcularPrecio();   // polimórfico, sin instanceof
            total += precio;
            modelo.addRow(new Object[]{
                b.getNumero(), b.getTipo(),
                b.getFuncion().getPelicula().getTitulo(),
                b.getAsiento(), b.getCliente().getNombre(),
                String.format("$%,.0f", precio)
            });
        }

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        tabla.setBackground(Tema.FONDO_PANEL);
        tabla.setForeground(Tema.TEXTO);
        tabla.setGridColor(Tema.BORDE);
        tabla.setSelectionBackground(Tema.VERDE_SUAVE);
        tabla.setSelectionForeground(Tema.VERDE);
        tabla.getTableHeader().setFont(Tema.FUENTE_BOLD);
        tabla.getTableHeader().setBackground(Tema.FONDO_CARD);
        tabla.getTableHeader().setForeground(Tema.VERDE);

        JScrollPane sp = new JScrollPane(tabla);
        sp.getViewport().setBackground(Tema.FONDO_PANEL);
        sp.setBorder(BorderFactory.createLineBorder(Tema.BORDE));

        JLabel totalLabel = new JLabel(String.format(
                "Total recaudado: $%,.0f      Boletas vendidas: %d",
                total, srv.getNumBoletas()));
        totalLabel.setFont(Tema.FUENTE_BOLD);
        totalLabel.setForeground(Tema.VERDE);
        totalLabel.setBorder(BorderFactory.createEmptyBorder(8, 2, 2, 2));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Tema.FONDO);
        top.add(titulo, BorderLayout.NORTH);
        top.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        add(top,        BorderLayout.NORTH);
        add(sp,         BorderLayout.CENTER);
        add(totalLabel, BorderLayout.SOUTH);
    }
}
