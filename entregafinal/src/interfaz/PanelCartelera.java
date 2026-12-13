package interfaz;

import modelo.Pelicula;
import modelo.Funcion;
import servicio.TaquillaService;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * PanelCartelera — muestra peliculas con buscador en vivo y funciones del dia.
 * Solo llama a TaquillaService; no contiene logica de negocio.
 */
public class PanelCartelera extends JPanel {

    private TaquillaService srv;
    private JTable          tablaPeliculas;
    private DefaultTableModel modeloPeliculas;
    private JTextField      campoBusqueda;

    public PanelCartelera(TaquillaService srv) {
        this.srv = srv;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construirUI();
    }

    private void construirUI() {
        // ── Buscador ─────────────────────────────────────────────────────────
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        panelBusqueda.add(new JLabel("Buscar pelicula:"));
        campoBusqueda = new JTextField(20);
        panelBusqueda.add(campoBusqueda);

        // Buscador en vivo con lambda (uso de DocumentListener)
        campoBusqueda.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate (javax.swing.event.DocumentEvent e){ filtrar(); }
            public void removeUpdate (javax.swing.event.DocumentEvent e){ filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e){ filtrar(); }
        });

        // ── Tabla de peliculas ────────────────────────────────────────────────
        String[] colPeli = {"Titulo", "Genero", "Duracion", "Clasificacion"};
        modeloPeliculas  = new DefaultTableModel(colPeli, 0) {
            public boolean isCellEditable(int r, int c){ return false; }
        };
        tablaPeliculas = new JTable(modeloPeliculas);
        tablaPeliculas.setRowHeight(24);
        tablaPeliculas.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        cargarPeliculas(srv.getPeliculas());

        // ── Tabla de funciones ────────────────────────────────────────────────
        String[] colFunc = {"ID", "Pelicula", "Sala", "Tipo", "Fecha", "Horario"};
        DefaultTableModel modeloFunc = new DefaultTableModel(colFunc, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };
        for (Funcion f : srv.getFunciones()) {
            modeloFunc.addRow(new Object[]{
                f.getId(), f.getPelicula().getTitulo(),
                f.getNumeroSala(), f.getTipoSala(), f.getFecha(), f.getHorario()
            });
        }
        JTable tablaFunc = new JTable(modeloFunc);
        tablaFunc.setRowHeight(24);
        tablaFunc.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        // ── Layout ───────────────────────────────────────────────────────────
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(tablaPeliculas),
                new JScrollPane(tablaFunc));
        split.setResizeWeight(0.5);
        split.setDividerLocation(220);

        JPanel top = new JPanel(new BorderLayout());
        top.add(new JLabel("  Peliculas en cartelera", SwingConstants.LEFT), BorderLayout.NORTH);
        top.add(panelBusqueda, BorderLayout.CENTER);

        add(top,   BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        JLabel labelFunc = new JLabel("  Funciones del dia");
        labelFunc.setFont(new Font("SansSerif", Font.BOLD, 12));
        // se muestra dentro del split inferior
    }

    private void filtrar() {
        String texto = campoBusqueda.getText().trim();
        ArrayList<Pelicula> res = srv.buscarPeliculas(texto);
        cargarPeliculas(res);
    }

    private void cargarPeliculas(java.util.List<Pelicula> lista) {
        modeloPeliculas.setRowCount(0);
        lista.forEach(p -> modeloPeliculas.addRow(new Object[]{
            p.getTitulo(), p.getGenero(), p.getDuracionMin() + " min", p.getClasificacion()
        }));
    }
}
