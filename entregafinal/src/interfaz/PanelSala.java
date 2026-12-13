package interfaz;

import modelo.Asiento;
import servicio.TaquillaService;
import excepciones.AsientoOcupadoException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * PanelSala — cuadricula de asientos como botones de colores.
 * Verde = libre, Rojo = ocupado, Amarillo = reservado.
 * El usuario puede liberar un asiento haciendo clic en uno ocupado.
 * Solo llama a TaquillaService; sin logica de negocio aqui.
 */
public class PanelSala extends JPanel {

    private static final Color COLOR_LIBRE_GEN  = new Color(100, 200, 100);
    private static final Color COLOR_LIBRE_PREF = new Color(100, 160, 240);
    private static final Color COLOR_LIBRE_VIP  = new Color(230, 180, 50);
    private static final Color COLOR_OCUPADO    = new Color(220, 60,  60);
    private static final Color COLOR_RESERVADO  = new Color(200, 140, 50);

    private TaquillaService srv;
    private JButton[][]     botones;

    public PanelSala(TaquillaService srv) {
        this.srv = srv;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construirUI();
    }

    private void construirUI() {
        // Titulo
        JLabel pantalla = new JLabel("▬▬▬▬▬▬▬▬▬  PANTALLA  ▬▬▬▬▬▬▬▬▬", SwingConstants.CENTER);
        pantalla.setFont(new Font("Monospaced", Font.BOLD, 14));
        pantalla.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Cuadricula
        JPanel grid = new JPanel(new GridLayout(6, 10, 4, 4));
        grid.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        botones = new JButton[6][10];

        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 10; c++) {
                final int ff = f, cc = c;
                Asiento a = srv.getAsiento(f, c);
                JButton btn = new JButton(a.codigo());
                btn.setFont(new Font("Monospaced", Font.PLAIN, 10));
                btn.setFocusPainted(false);
                btn.setToolTipText(a.getTipo() + " | " + a.getEstado());
                actualizarColorBoton(btn, a);

                btn.addActionListener(e -> manejarClicAsiento(ff, cc, btn));
                botones[f][c] = btn;
                grid.add(btn);
            }
        }

        // Leyenda
        JPanel leyenda = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 4));
        leyenda.add(botonLeyenda("General libre",  COLOR_LIBRE_GEN));
        leyenda.add(botonLeyenda("Preferencial",   COLOR_LIBRE_PREF));
        leyenda.add(botonLeyenda("VIP",             COLOR_LIBRE_VIP));
        leyenda.add(botonLeyenda("Ocupado",         COLOR_OCUPADO));
        leyenda.add(botonLeyenda("Reservado",       COLOR_RESERVADO));

        JLabel libresLabel = new JLabel(
                "Asientos libres: " + srv.contarAsientosLibres(), SwingConstants.CENTER);
        libresLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(leyenda,    BorderLayout.CENTER);
        sur.add(libresLabel,BorderLayout.SOUTH);

        add(pantalla,       BorderLayout.NORTH);
        add(new JScrollPane(grid), BorderLayout.CENTER);
        add(sur,            BorderLayout.SOUTH);
    }

    private void manejarClicAsiento(int fila, int col, JButton btn) {
        Asiento a = srv.getAsiento(fila, col);
        if (a.estaLibre()) {
            JOptionPane.showMessageDialog(this,
                    "Asiento " + a.codigo() + " esta libre.\n" +
                    "Para ocuparlo, usa la pestana 'Vender Boleta'.",
                    "Asiento libre", JOptionPane.INFORMATION_MESSAGE);
        } else {
            int res = JOptionPane.showConfirmDialog(this,
                    "Asiento " + a.codigo() + " esta " + a.getEstado() +
                    ".\n¿Desea liberarlo?",
                    "Gestionar asiento", JOptionPane.YES_NO_OPTION);
            if (res == JOptionPane.YES_OPTION) {
                srv.liberarAsiento(fila, col);
                actualizarColorBoton(btn, a);
                btn.setToolTipText(a.getTipo() + " | " + a.getEstado());
            }
        }
    }

    private void actualizarColorBoton(JButton btn, Asiento a) {
        switch (a.getEstado()) {
            case OCUPADO   -> { btn.setBackground(COLOR_OCUPADO);   btn.setForeground(Color.WHITE); }
            case RESERVADO -> { btn.setBackground(COLOR_RESERVADO); btn.setForeground(Color.WHITE); }
            default -> {
                switch (a.getTipo()) {
                    case "VIP"          -> btn.setBackground(COLOR_LIBRE_VIP);
                    case "PREFERENCIAL" -> btn.setBackground(COLOR_LIBRE_PREF);
                    default             -> btn.setBackground(COLOR_LIBRE_GEN);
                }
                btn.setForeground(Color.BLACK);
            }
        }
    }

    private JLabel botonLeyenda(String texto, Color color) {
        JLabel l = new JLabel("  " + texto + "  ");
        l.setOpaque(true);
        l.setBackground(color);
        l.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        l.setFont(new Font("SansSerif", Font.PLAIN, 11));
        return l;
    }
}
