package interfaz;

import modelo.Pelicula;
import modelo.Funcion;
import servicio.TaquillaService;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

/**
 * PanelCartelera — peliculas con buscador en vivo + funciones del dia.
 * Estilo oscuro. Solo llama a TaquillaService.
 */
public class PanelCartelera extends JPanel {

    private TaquillaService   srv;
    private DefaultTableModel modeloPeliculas;
    private JTextField        campoBusqueda;

    public PanelCartelera(TaquillaService srv) {
        this.srv = srv;
        setBackground(Tema.FONDO);
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        construirUI();
    }

    private void construirUI() {
        // ── Titulo hero estilo landing ────────────────────────────────────────
        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBackground(Tema.FONDO);

        JLabel badge = new JLabel("\u25CF  Cartelera de hoy");
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));
        badge.setForeground(Tema.VERDE);
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titulo = new JLabel("Peliculas en cartelera");
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        hero.add(badge);
        hero.add(Box.createVerticalStrut(4));
        hero.add(titulo);
        hero.add(Box.createVerticalStrut(10));

        // ── Buscador ──────────────────────────────────────────────────────────
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        panelBusqueda.setBackground(Tema.FONDO);
        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setForeground(Tema.TEXTO_GRIS);
        panelBusqueda.add(lblBuscar);
        campoBusqueda = new JTextField(24);
        campoBusqueda.putClientProperty("JTextField.placeholderText", "Escribe parte del titulo...");
        panelBusqueda.add(campoBusqueda);
        hero.add(panelBusqueda);
        hero.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoBusqueda.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate (javax.swing.event.DocumentEvent e){ filtrar(); }
            public void removeUpdate (javax.swing.event.DocumentEvent e){ filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e){ filtrar(); }
        });

        // ── Tabla de peliculas ─────────────────────────────────────────────────
        String[] colPeli = {"Titulo", "Genero", "Duracion", "Clasificacion"};
        modeloPeliculas  = new DefaultTableModel(colPeli, 0) {
            public boolean isCellEditable(int r, int c){ return false; }
        };
        JTable tablaPeliculas = new JTable(modeloPeliculas);
        estilizarTabla(tablaPeliculas);
        cargarPeliculas(srv.getPeliculas());

        // ── Tabla de funciones ─────────────────────────────────────────────────
        String[] colFunc = {"ID", "Pelicula", "Sala", "Tipo", "Fecha", "Horario"};
        DefaultTableModel modeloFunc = new DefaultTableModel(colFunc, 0){
            public boolean isCellEditable(int r, int c){ return false; }
        };
        for (Funcion f : srv.getFunciones()) {
            modeloFunc.addRow(new Object[]{
                "F" + f.getId(), f.getPelicula().getTitulo(),
                f.getNumeroSala(), f.getTipoSala(), f.getFecha(), f.getHorario()
            });
        }
        JTable tablaFunc = new JTable(modeloFunc);
        estilizarTabla(tablaFunc);

        JScrollPane spPeli = new JScrollPane(tablaPeliculas);
        spPeli.getViewport().setBackground(Tema.FONDO_PANEL);
        spPeli.setBorder(BorderFactory.createLineBorder(Tema.BORDE));

        JLabel tituloFunc = new JLabel("  Funciones programadas");
        tituloFunc.setFont(Tema.FUENTE_SUBTIT);
        tituloFunc.setForeground(Tema.TEXTO);

        JPanel panelFunc = new JPanel(new BorderLayout(0, 6));
        panelFunc.setBackground(Tema.FONDO);
        panelFunc.add(tituloFunc, BorderLayout.NORTH);
        JScrollPane spFunc = new JScrollPane(tablaFunc);
        spFunc.getViewport().setBackground(Tema.FONDO_PANEL);
        spFunc.setBorder(BorderFactory.createLineBorder(Tema.BORDE));
        panelFunc.add(spFunc, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, spPeli, panelFunc);
        split.setBackground(Tema.FONDO);
        split.setBorder(null);
        split.setResizeWeight(0.5);
        split.setDividerLocation(230);

        add(hero,  BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);
    }

    private void estilizarTabla(JTable t) {
        t.setRowHeight(26);
        t.setBackground(Tema.FONDO_PANEL);
        t.setForeground(Tema.TEXTO);
        t.setGridColor(Tema.BORDE);
        t.setSelectionBackground(Tema.VERDE_SUAVE);
        t.setSelectionForeground(Tema.VERDE);
        t.getTableHeader().setFont(Tema.FUENTE_BOLD);
        t.getTableHeader().setBackground(Tema.FONDO_CARD);
        t.getTableHeader().setForeground(Tema.VERDE);
    }

    private void filtrar() {
        cargarPeliculas(srv.buscarPeliculas(campoBusqueda.getText().trim()));
    }

    private void cargarPeliculas(java.util.List<Pelicula> lista) {
        modeloPeliculas.setRowCount(0);
        lista.forEach(p -> modeloPeliculas.addRow(new Object[]{
            p.getTitulo(), p.getGenero(), p.getDuracionMin() + " min", p.getClasificacion()
        }));
    }
}
