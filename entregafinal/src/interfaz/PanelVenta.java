package interfaz;

import modelo.*;
import servicio.TaquillaService;
import excepciones.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * PanelVenta — formulario para comprar una boleta (estilo oscuro).
 * Muestra errores en la interfaz (no en consola). Solo llama a TaquillaService.
 */
public class PanelVenta extends JPanel {

    private TaquillaService  srv;
    private VentanaPrincipal ventana;

    private JTextField        campoNombre, campoCedula;
    private JCheckBox         checkEstudiante;
    private JComboBox<String> comboFuncion, comboTipo;
    private JSpinner          spinFila, spinCol;
    private ImpresoraRecibo   impresora;
    private JLabel            labelPrecioPreview;

    public PanelVenta(TaquillaService srv, VentanaPrincipal ventana) {
        this.srv     = srv;
        this.ventana = ventana;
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
        JLabel badge = new JLabel("\u25CF  Punto de venta");
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));
        badge.setForeground(Tema.VERDE);
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel titulo = new JLabel("Vender boleta");
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        hero.add(badge);
        hero.add(Box.createVerticalStrut(4));
        hero.add(titulo);

        // ── Formulario ────────────────────────────────────────────────────────
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Tema.FONDO_CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 6, 5, 6);
        g.anchor = GridBagConstraints.WEST;
        g.fill   = GridBagConstraints.HORIZONTAL;

        int row = 0;
        g.gridx=0; g.gridy=row; g.weightx=0; form.add(etiqueta("Nombre"), g);
        g.gridx=1; g.weightx=1; campoNombre = new JTextField(16); form.add(campoNombre, g); row++;

        g.gridx=0; g.gridy=row; g.weightx=0; form.add(etiqueta("Cedula"), g);
        g.gridx=1; g.weightx=1; campoCedula = new JTextField(12); form.add(campoCedula, g); row++;

        g.gridx=0; g.gridy=row; g.gridwidth=2;
        checkEstudiante = new JCheckBox("Es estudiante (descuento 15%)");
        checkEstudiante.setBackground(Tema.FONDO_CARD);
        checkEstudiante.setForeground(Tema.TEXTO_GRIS);
        checkEstudiante.addActionListener(e -> actualizarPreview());
        form.add(checkEstudiante, g); g.gridwidth=1; row++;

        g.gridx=0; g.gridy=row; g.weightx=0; form.add(etiqueta("Funcion"), g);
        g.gridx=1; g.weightx=1;
        ArrayList<Funcion> funcs = srv.getFunciones();
        String[] funcItems = new String[funcs.size()];
        for (int i=0; i<funcs.size(); i++)
            funcItems[i] = "F" + funcs.get(i).getId() + " - " + funcs.get(i).getPelicula().getTitulo()
                         + " (" + funcs.get(i).getHorario() + ")";
        comboFuncion = new JComboBox<>(funcItems);
        form.add(comboFuncion, g); row++;

        g.gridx=0; g.gridy=row; g.weightx=0; form.add(etiqueta("Tipo boleta"), g);
        g.gridx=1; g.weightx=1;
        comboTipo = new JComboBox<>(new String[]{
            "General ($14.000)",
            "Preferencial + Combo ($21.000)",
            "VIP ($25.000)",
            "VIP + Cena ($40.000)"
        });
        comboTipo.addActionListener(e -> actualizarPreview());
        form.add(comboTipo, g); row++;

        g.gridx=0; g.gridy=row; g.weightx=0; form.add(etiqueta("Fila (0=A..5=F)"), g);
        g.gridx=1; g.weightx=1;
        spinFila = new JSpinner(new SpinnerNumberModel(0, 0, 5, 1));
        form.add(spinFila, g); row++;

        g.gridx=0; g.gridy=row; g.weightx=0; form.add(etiqueta("Columna (0-9)"), g);
        g.gridx=1; g.weightx=1;
        spinCol = new JSpinner(new SpinnerNumberModel(0, 0, 9, 1));
        form.add(spinCol, g); row++;

        g.gridx=0; g.gridy=row; g.gridwidth=2;
        labelPrecioPreview = new JLabel("Precio estimado: $14.000");
        labelPrecioPreview.setFont(Tema.FUENTE_BOLD);
        labelPrecioPreview.setForeground(Tema.VERDE);
        form.add(labelPrecioPreview, g); g.gridwidth=1; row++;

        g.gridx=0; g.gridy=row; g.gridwidth=2;
        JButton btnComprar = new JButton("Comprar boleta");
        btnComprar.setFont(Tema.FUENTE_BOLD);
        btnComprar.setBackground(Tema.VERDE);
        btnComprar.setForeground(Tema.FONDO);
        btnComprar.setFocusPainted(false);
        btnComprar.addActionListener(e -> comprar());
        form.add(btnComprar, g);

        // ── Impresora de recibo animada ────────────────────────────────────────
        impresora = new ImpresoraRecibo();
        JScrollPane scrollFactura = new JScrollPane(impresora);
        scrollFactura.getViewport().setBackground(Tema.FONDO);
        scrollFactura.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        scrollFactura.getVerticalScrollBar().setUnitIncrement(16);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, scrollFactura);
        split.setBackground(Tema.FONDO);
        split.setBorder(null);
        split.setDividerLocation(400);
        split.setResizeWeight(0.5);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Tema.FONDO);
        top.add(hero, BorderLayout.NORTH);
        top.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        add(top,   BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        actualizarPreview();
    }

    private JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(Tema.TEXTO_GRIS);
        l.setFont(Tema.FUENTE_NORMAL);
        return l;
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

        Funcion funcion = srv.getFunciones().get(comboFuncion.getSelectedIndex());
        int tipoBoleta  = comboTipo.getSelectedIndex() + 1;
        int fila = (int) spinFila.getValue();
        int col  = (int) spinCol.getValue();

        try {
            Boleta b = srv.venderBoleta(tipoBoleta, fila, col, funcion, cliente);
            mostrarFactura(b, cliente);
            ventana.refrescar();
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
        // Armar las lineas del recibo que "imprimira" la impresora animada
        java.util.List<String> lineas = new ArrayList<>();
        lineas.add("----------------------------------");
        lineas.add(String.format("%-11s %s", "Cliente:",  recortar(cliente.getNombre(), 20)));
        lineas.add(String.format("%-11s %s", "Cedula:",   cliente.getCedula()));
        lineas.add(String.format("%-11s %s", "Pelicula:", recortar(b.getFuncion().getPelicula().getTitulo(), 20)));
        lineas.add(String.format("%-11s %s", "Funcion:",  b.getFuncion().getHorario()));
        lineas.add(String.format("%-11s %s", "Tipo:",     b.getTipo()));
        lineas.add(String.format("%-11s %s", "Asiento:",  b.getAsiento()));
        lineas.add("----------------------------------");
        if (cliente.isEstudiante())
            lineas.add(String.format("%-11s %s", "Descuento:", "15% estudiante"));
        lineas.add("");
        lineas.add(String.format("%-11s $%,.0f", "TOTAL:", b.calcularPrecio()));
        lineas.add("==================================");
        lineas.add("");
        lineas.add(String.format("Puntos acumulados: %d", cliente.getPuntos()));
        if (cliente.puedeRedimirPuntos())
            lineas.add("* Elegible para canje de puntos!");
        lineas.add("");
        lineas.add("    Gracias por su compra");
        lineas.add("   Disfrute la funcion :)");

        // Lanzar la animacion de impresion
        impresora.imprimir("FACTURA CINEX", lineas);
    }

    /** Recorta un texto a maxChars anadiendo '.' si es muy largo. */
    private String recortar(String s, int maxChars) {
        if (s.length() <= maxChars) return s;
        return s.substring(0, maxChars - 1) + ".";
    }

    private void actualizarPreview() {
        int tipo = comboTipo == null ? 1 : comboTipo.getSelectedIndex() + 1;
        boolean est = checkEstudiante != null && checkEstudiante.isSelected();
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
