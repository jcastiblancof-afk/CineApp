package interfaz;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;

/**
 * Splash — pantalla de bienvenida animada al abrir la app.
 * Muestra el logo CINEX con un fade-in y una barra de carga,
 * luego se cierra sola y abre la ventana principal.
 */
public class Splash extends JWindow {

    private float  alpha      = 0f;      // opacidad del logo (0..1)
    private double progreso   = 0.0;     // barra de carga (0..1)
    private double pulso      = 0.0;     // para el punto que late

    public Splash() {
        setSize(460, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g0) {
                super.paintComponent(g0);
                Graphics2D g = (Graphics2D) g0;
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                int w = getWidth(), h = getHeight();

                // Fondo negro
                g.setColor(Tema.FONDO);
                g.fillRect(0, 0, w, h);

                // Punto verde que late (pulso)
                int cx = w / 2, cy = h / 2 - 30;
                float pulseAlpha = (float) (0.5 + 0.5 * Math.sin(pulso));
                int halo = (int) (26 + 10 * Math.sin(pulso));
                g.setColor(new Color(0x2E, 0xCC, 0x87,
                        (int) (40 * pulseAlpha * alpha)));
                g.fillOval(cx - halo, cy - 42 - halo + 8, halo * 2, halo * 2);

                g.setColor(conAlpha(Tema.VERDE, alpha));
                g.fillOval(cx - 10, cy - 44, 20, 20);

                // Logo "CINEX"
                g.setFont(new Font("SansSerif", Font.BOLD, 46));
                g.setColor(conAlpha(Tema.TEXTO, alpha));
                String logo = "CINEX";
                FontMetrics fm = g.getFontMetrics();
                g.drawString(logo, cx - fm.stringWidth(logo) / 2, cy + 20);

                // Tagline
                g.setFont(new Font("SansSerif", Font.PLAIN, 14));
                g.setColor(conAlpha(Tema.TEXTO_GRIS, alpha));
                String tag = "Tu taquilla, bajo control";
                g.drawString(tag, cx - g.getFontMetrics().stringWidth(tag) / 2, cy + 46);

                // Barra de carga
                int barW = 240, barX = cx - barW / 2, barY = h - 56, barH = 5;
                g.setColor(Tema.FONDO_CARD);
                g.fillRoundRect(barX, barY, barW, barH, 4, 4);
                g.setColor(Tema.VERDE);
                g.fillRoundRect(barX, barY, (int) (barW * progreso), barH, 4, 4);

                // Borde verde sutil de la ventana
                g.setColor(Tema.BORDE);
                g.drawRect(0, 0, w - 1, h - 1);
            }
        };
        setContentPane(panel);
    }

    private Color conAlpha(Color c, float a) {
        a = Math.max(0, Math.min(1, a));
        return new Color(c.getRed(), c.getGreen(), c.getBlue(), (int) (255 * a));
    }

    /**
     * Muestra el splash, lo anima, y al terminar ejecuta 'alAbrir'
     * (que debe abrir la ventana principal).
     */
    public void mostrar(Runnable alAbrir) {
        setVisible(true);

        final long inicio = System.currentTimeMillis();
        final int duracion = 2200;  // ms totales

        Timer t = new Timer(16, null);
        t.addActionListener(e -> {
            long transcurrido = System.currentTimeMillis() - inicio;
            double p = Math.min(1.0, (double) transcurrido / duracion);

            // Fade-in del logo en el primer 40%
            alpha    = (float) Math.min(1.0, p / 0.4);
            progreso = Anim.easeOut(p);
            pulso   += 0.18;

            repaint();

            if (p >= 1.0) {
                t.stop();
                // Fade-out rapido y cerrar
                Timer fade = new Timer(16, null);
                final long fi = System.currentTimeMillis();
                fade.addActionListener(ev -> {
                    double fp = Math.min(1.0, (System.currentTimeMillis() - fi) / 350.0);
                    alpha = (float) (1.0 - fp);
                    repaint();
                    if (fp >= 1.0) {
                        fade.stop();
                        dispose();
                        alAbrir.run();
                    }
                });
                fade.start();
            }
        });
        t.start();
    }
}
