package interfaz;

import modelo.Asiento;
import servicio.TaquillaService;

import javax.swing.*;
import java.awt.*;

/**
 * PanelSala — cuadricula de asientos como botones de colores (estilo oscuro).
 * El usuario puede liberar un asiento ocupado haciendo clic.
 * Solo llama a TaquillaService; sin logica de negocio aqui.
 */
public class PanelSala extends JPanel {

    private TaquillaService srv;
    private JButton[][]     botones;
    private JLabel          libresLabel;

    public PanelSala(TaquillaService srv) {
        this.srv = srv;
        setBackground(Tema.FONDO);
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        construirUI();
    }

    private void construirUI() {
        // ── Pantalla ──────────────────────────────────────────────────────────
        JLabel pantalla = new JLabel("P A N T A L L A", SwingConstants.CENTER);
        pantalla.setFont(new Font("SansSerif", Font.BOLD, 14));
        pantalla.setForeground(Tema.FONDO);
        pantalla.setOpaque(true);
        pantalla.setBackground(Tema.VERDE);
        pantalla.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        // ── Cuadricula ────────────────────────────────────────────────────────
        JPanel grid = new JPanel(new GridLayout(6, 10, 6, 6));
        grid.setBackground(Tema.FONDO);
        grid.setBorder(BorderFactory.createEmptyBorder(16, 8, 8, 8));
        botones = new JButton[6][10];

        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 10; c++) {
                final int ff = f, cc = c;
                Asiento a = srv.getAsiento(f, c);
                JButton btn = new JButton(a.codigo());
                btn.setFont(new Font("SansSerif", Font.BOLD, 11));
                btn.setFocusPainted(false);
                btn.setBorderPainted(false);
                btn.setToolTipText(a.getTipo() + " - " + a.getEstado());
                aplicarColor(btn, a);
                btn.addActionListener(e -> manejarClic(ff, cc, btn));
                // Efecto hover: el asiento se aclara suavemente al pasar el mouse
                final Color[] base = { btn.getBackground() };
                btn.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                        base[0] = btn.getBackground();
                        btn.setBackground(Anim.mezclar(base[0], Color.WHITE, 0.25));
                    }
                    @Override public void mouseExited(java.awt.event.MouseEvent e) {
                        btn.setBackground(base[0]);
                    }
                });
                botones[f][c] = btn;
                grid.add(btn);
            }
        }

        // ── Leyenda ───────────────────────────────────────────────────────────
        JPanel leyenda = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 6));
        leyenda.setBackground(Tema.FONDO);
        leyenda.add(chip("General",      Tema.ASIENTO_GENERAL));
        leyenda.add(chip("Preferencial", Tema.ASIENTO_PREFERENCIAL));
        leyenda.add(chip("VIP",          Tema.ASIENTO_VIP));
        leyenda.add(chip("Ocupado",      Tema.ASIENTO_OCUPADO));
        leyenda.add(chip("Reservado",    Tema.ASIENTO_RESERVADO));

        libresLabel = new JLabel("Asientos libres: " + srv.contarAsientosLibres(),
                SwingConstants.CENTER);
        libresLabel.setFont(Tema.FUENTE_BOLD);
        libresLabel.setForeground(Tema.VERDE);
        libresLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        JPanel sur = new JPanel(new BorderLayout());
        sur.setBackground(Tema.FONDO);
        sur.add(leyenda,     BorderLayout.CENTER);
        sur.add(libresLabel, BorderLayout.SOUTH);

        add(pantalla, BorderLayout.NORTH);
        add(grid,     BorderLayout.CENTER);
        add(sur,      BorderLayout.SOUTH);
    }

    private void manejarClic(int fila, int col, JButton btn) {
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
                Color desde = btn.getBackground();
                srv.liberarAsiento(fila, col);
                Color hasta = colorDe(a);
                // Transicion suave de color del asiento liberado
                Anim.tween(450, p -> btn.setBackground(Anim.mezclar(desde, hasta, p)), null);
                btn.setForeground(Tema.TEXTO_GRIS);
                btn.setToolTipText(a.getTipo() + " - " + a.getEstado());
                animarContadorLibres();
            }
        }
    }

    private void aplicarColor(JButton btn, Asiento a) {
        btn.setBackground(colorDe(a));
        btn.setForeground(a.estaLibre() ? Tema.TEXTO_GRIS : Tema.TEXTO);
    }

    /** Color que corresponde al estado/tipo de un asiento. */
    private Color colorDe(Asiento a) {
        switch (a.getEstado()) {
            case OCUPADO:   return Tema.ASIENTO_OCUPADO;
            case RESERVADO: return Tema.ASIENTO_RESERVADO;
            default:
                switch (a.getTipo()) {
                    case "VIP":          return Tema.ASIENTO_VIP;
                    case "PREFERENCIAL": return Tema.ASIENTO_PREFERENCIAL;
                    default:             return Tema.ASIENTO_GENERAL;
                }
        }
    }

    /** Anima el contador de asientos libres (count-up corto). */
    private void animarContadorLibres() {
        int libres = srv.contarAsientosLibres();
        Anim.countUp(libres, 400, v -> libresLabel.setText("Asientos libres: " + v));
    }

    private JLabel chip(String texto, Color color) {
        JLabel l = new JLabel("  " + texto + "  ");
        l.setOpaque(true);
        l.setBackground(color);
        l.setForeground(Tema.TEXTO);
        l.setFont(new Font("SansSerif", Font.PLAIN, 11));
        l.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        return l;
    }
}
