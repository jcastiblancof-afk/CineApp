package interfaz;

import modelo.*;
import servicio.TaquillaService;
import excepciones.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * PanelVenta — formulario para comprar una boleta.
 * Muestra errores en la interfaz (no en consola).
 * Solo llama a TaquillaService.
 */
public class PanelVenta extends JPanel {

    private TaquillaService srv;
    private JTabbedPane     tabs;

    // Campos del formulario
    private JTextField  campoNombre, campoCedula;
    private JCheckBox   checkEstudiante;
    private JComboBox<String> comboFuncion;
    private JComboBox<String> comboTipo;
    private JSpinner    spinFila, spinCol;
    private JTextArea   areaFactura;
    private JLabel      labelPrecioPreview;

    public PanelVenta(TaquillaService srv, JTabbedPane tabs) {
        this.srv  = srv;
        this.tabs = tabs;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construirUI();
    }

    private void construirUI() {
        // ── Formulario izquierdo ──────────────────────────────────────────────
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Datos de la compra"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.anchor = GridBagConstraints.WEST;
        g.fill   = GridBagConstraints.HORIZONTAL;

        int row = 0;
        // Nombre
        g.gridx=0; g.gridy=row; g.weightx=0; form.add(new JLabel("Nombre:"), g);
        g.gridx=1; g.weightx=1; campoNombre = new JTextField(16); form.add(campoNombre, g);
        row++;

        // Cedula
        g.gridx=0; g.gridy=row; g.weightx=0; form.add(new JLabel("Cedula:"), g);
        g.gridx=1; g.weightx=1; campoCedula = new JTextField(12); form.add(campoCedula, g);
        row++;

        // Estudiante
        g.gridx=0; g.gridy=row; g.gridwidth=2;
        checkEstudiante = new JCheckBox("Es estudiante (descuento 15%)");
        checkEstudiante.addActionListener(e -> actualizarPrecioPreview());
        form.add(checkEstudiante, g);
        g.gridwidth=1; row++;

        // Funcion
        g.gridx=0; g.gridy=row; g.weightx=0; form.add(new JLabel("Funcion:"), g);
        g.gridx=1; g.weightx=1;
        ArrayList<Funcion> funcs = srv.getFunciones();
        String[] funcItems = new String[funcs.size()];
        for (int i=0; i<funcs.size(); i++)
            funcItems[i] = "[F" + funcs.get(i).getId() + "] " + funcs.get(i).getPelicula().getTitulo()
                         + " " + funcs.get(i).getHorario();
        comboFuncion = new JComboBox<>(funcItems);
        form.add(comboFuncion, g); row++;

        // Tipo de boleta
        g.gridx=0; g.gridy=row; g.weightx=0; form.add(new JLabel("Tipo boleta:"), g);
        g.gridx=1; g.weightx=1;
        comboTipo = new JComboBox<>(new String[]{
            "1 - General ($14.000)",
            "2 - Preferencial + Combo ($21.000)",
            "3 - VIP ($25.000)",
            "4 - VIP + Cena ($40.000)"
        });
        comboTipo.addActionListener(e -> actualizarPrecioPreview());
        form.add(comboTipo, g); row++;

        // Fila y Columna
        g.gridx=0; g.gridy=row; g.weightx=0; form.add(new JLabel("Fila (0=A … 5=F):"), g);
        g.gridx=1; g.weightx=1;
        spinFila = new JSpinner(new SpinnerNumberModel(0, 0, 5, 1));
        form.add(spinFila, g); row++;

        g.gridx=0; g.gridy=row; g.weightx=0; form.add(new JLabel("Columna (0-9):"), g);
        g.gridx=1; g.weightx=1;
        spinCol = new JSpinner(new SpinnerNumberModel(0, 0, 9, 1));
        form.add(spinCol, g); row++;

        // Preview de precio
        g.gridx=0; g.gridy=row; g.gridwidth=2;
        labelPrecioPreview = new JLabel("Precio estimado: $14.000");
        labelPrecioPreview.setFont(new Font("SansSerif", Font.BOLD, 13));
        labelPrecioPreview.setForeground(new Color(0, 100, 0));
        form.add(labelPrecioPreview, g); g.gridwidth=1; row++;

        // Boton comprar
        g.gridx=0; g.gridy=row; g.gridwidth=2;
        JButton btnComprar = new JButton("🎟  Comprar Boleta");
        btnComprar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnComprar.setBackground(new Color(30, 100, 180));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.addActionListener(e -> comprar());
        form.add(btnComprar, g);

        // ── Factura derecha ───────────────────────────────────────────────────
        areaFactura = new JTextArea(18, 30);
        areaFactura.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaFactura.setEditable(false);
        areaFactura.setText("La factura aparecera aqui despues de la compra.");
        JScrollPane scrollFactura = new JScrollPane(areaFactura);
        scrollFactura.setBorder(BorderFactory.createTitledBorder("Factura"));

        // ── Layout final ──────────────────────────────────────────────────────
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, scrollFactura);
        split.setDividerLocation(360);
        add(split, BorderLayout.CENTER);

        actualizarPrecioPreview();
    }

    private void comprar() {
        String nombre = campoNombre.getText().trim();
        String cedula = campoCedula.getText().trim();

        if (nombre.isEmpty() || cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nombre y cedula son obligatorios.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean est = checkEstudiante.isSelected();
        Cliente cliente = new Cliente(nombre, cedula, est);

        int idxFuncion = comboFuncion.getSelectedIndex();
        Funcion funcion = srv.getFunciones().get(idxFuncion);

        int tipoBoleta = comboTipo.getSelectedIndex() + 1;
        int fila = (int) spinFila.getValue();
        int col  = (int) spinCol.getValue();

        try {
            Boleta b = srv.venderBoleta(tipoBoleta, fila, col, funcion, cliente);
            mostrarFactura(b, cliente);
            // Actualizar pestana sala
            tabs.setComponentAt(2, new PanelSala(srv));
            tabs.setComponentAt(3, new PanelBoletas(srv));
            tabs.setComponentAt(4, new PanelResumen(srv));
        } catch (AsientoOcupadoException e) {
            JOptionPane.showMessageDialog(this,
                    "El asiento " + e.getCodigoAsiento() + " ya esta ocupado.\n" +
                    "Seleccione otro asiento.",
                    "Asiento no disponible", JOptionPane.ERROR_MESSAGE);
        } catch (FuncionNoDisponibleException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Funcion no disponible", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarFactura(Boleta b, Cliente cliente) {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════╗\n");
        sb.append("║           FACTURA CINEX                  ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("║  %-12s : %-26s║%n", "Cliente",   cliente.getNombre()));
        sb.append(String.format("║  %-12s : %-26s║%n", "Cedula",    cliente.getCedula()));
        sb.append(String.format("║  %-12s : %-26s║%n", "Pelicula",  b.getFuncion().getPelicula().getTitulo()));
        sb.append(String.format("║  %-12s : %-26s║%n", "Tipo",      b.getTipo()));
        sb.append(String.format("║  %-12s : %-26s║%n", "Asiento",   b.getAsiento()));
        sb.append("║──────────────────────────────────────────║\n");
        if (cliente.isEstudiante())
            sb.append(String.format("║  %-12s : %-26s║%n", "Descuento", "15% estudiante"));
        sb.append(String.format("║  %-12s : $%-25,.0f║%n", "TOTAL", b.calcularPrecio()));
        sb.append("╚══════════════════════════════════════════╝\n");
        sb.append(String.format("%nPuntos acumulados del cliente: %d", cliente.getPuntos()));
        areaFactura.setText(sb.toString());
    }

    private void actualizarPrecioPreview() {
        int tipo = comboTipo.getSelectedIndex() + 1;
        boolean est = checkEstudiante.isSelected();
        double precio;
        switch (tipo) {
            case 2  -> precio = est ? 21000 * 0.85 : 21000;
            case 3  -> precio = 25000;
            case 4  -> precio = 40000;
            default -> precio = est ? 14000 * 0.85 : 14000;
        }
        labelPrecioPreview.setText(String.format("Precio estimado: $%,.0f", precio));
    }
}
