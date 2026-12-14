package interfaz;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.List;

/**
 * ImpresoraRecibo — recrea en Swing el efecto de una impresora termica
 * que "imprime" la factura: el papel sale deslizandose hacia abajo,
 * con borde dentado y una pantalla de estado (Procesando -> Imprimiendo -> Listo).
 *
 * Inspirado en un componente web de recibo animado, reimplementado en Java
 * puro con un javax.swing.Timer para la animacion.
 *
 * Solo dibuja; el texto de la factura se lo pasa PanelVenta.
 */
public class ImpresoraRecibo extends JPanel {

    public enum Etapa { PROCESANDO, IMPRIMIENDO, COMPLETO }

    private Etapa    etapa       = Etapa.PROCESANDO;
    private double   avance      = 0.0;   // 0..1 cuanto papel ha salido
    private double   anguloSpin  = 0.0;   // giro del indicador de "procesando"
    private String[] lineas      = new String[0];
    private String   titulo      = "CINEX";

    private Timer timerImpresion;
    private Timer timerSpin;

    // Colores (paleta oscura verde del proyecto)
    private static final Color CARCASA   = new Color(0x1A, 0x1A, 0x1A);
    private static final Color CARCASA_B = new Color(0x2A, 0x2A, 0x2A);
    private static final Color PANTALLA  = new Color(0x0A, 0x0A, 0x0A);
    private static final Color PAPEL     = new Color(0xF4, 0xF4, 0xF0);
    private static final Color TINTA     = new Color(0x1A, 0x1A, 0x1A);
    private static final Color VERDE     = new Color(0x2E, 0xCC, 0x87);
    private static final Color GRIS_TXT  = new Color(0xA0, 0xA0, 0xA0);

    public ImpresoraRecibo() {
        setBackground(Tema.FONDO);
        setPreferredSize(new Dimension(320, 520));

        // Timer del giro del spinner (indicador "procesando")
        timerSpin = new Timer(40, e -> {
            anguloSpin += 0.25;
            if (etapa != Etapa.COMPLETO) repaint(0, 0, getWidth(), 60);
        });

        // Timer del avance del papel
        timerImpresion = new Timer(16, e -> {
            avance += 0.012;               // velocidad de salida
            if (avance >= 1.0) {
                avance = 1.0;
                etapa  = Etapa.COMPLETO;
                timerImpresion.stop();
                timerSpin.stop();
            }
            repaint();
        });
    }

    /**
     * Inicia la animacion de impresion con las lineas de la factura.
     */
    public void imprimir(String tituloFactura, List<String> lineasFactura) {
        this.titulo = tituloFactura;
        this.lineas = lineasFactura.toArray(new String[0]);
        this.etapa  = Etapa.PROCESANDO;
        this.avance = 0.0;
        this.anguloSpin = 0.0;

        timerSpin.start();
        repaint();

        // Tras un breve "procesando", empieza a imprimir
        Timer arranque = new Timer(900, e -> {
            etapa = Etapa.IMPRIMIENDO;
            timerImpresion.start();
            ((Timer) e.getSource()).stop();
        });
        arranque.setRepeats(false);
        arranque.start();
    }

    /** Limpia la impresora (sin recibo). */
    public void limpiar() {
        timerImpresion.stop();
        timerSpin.stop();
        lineas = new String[0];
        etapa  = Etapa.PROCESANDO;
        avance = 0.0;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int cx = w / 2;

        int printerW = 260;
        int printerX = cx - printerW / 2;
        int printerY = 16;
        int printerH = 96;

        // ── El papel (se dibuja primero, detras de la carcasa) ────────────────
        if (etapa != Etapa.PROCESANDO && lineas.length > 0) {
            dibujarPapel(g, cx, printerY + printerH);
        }

        // ── Carcasa de la impresora ───────────────────────────────────────────
        g.setColor(CARCASA);
        g.fillRoundRect(printerX, printerY, printerW, printerH, 24, 24);
        g.setColor(CARCASA_B);
        g.drawRoundRect(printerX, printerY, printerW, printerH, 24, 24);

        // Pantalla de estado dentro de la carcasa
        int scrX = printerX + 16, scrY = printerY + 14, scrW = printerW - 32, scrH = 40;
        g.setColor(PANTALLA);
        g.fillRoundRect(scrX, scrY, scrW, scrH, 12, 12);

        // Indicador (spinner girando o check)
        int icoX = scrX + 20, icoY = scrY + scrH / 2;
        if (etapa == Etapa.COMPLETO) {
            // Check verde
            g.setColor(VERDE);
            g.setStroke(new BasicStroke(2.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.drawLine(icoX - 5, icoY, icoX - 1, icoY + 4);
            g.drawLine(icoX - 1, icoY + 4, icoX + 6, icoY - 5);
        } else {
            // Spinner (arco girando)
            g.setColor(GRIS_TXT);
            g.setStroke(new BasicStroke(2.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int r = 7;
            int start = (int) Math.toDegrees(anguloSpin) % 360;
            g.drawArc(icoX - r, icoY - r, r * 2, r * 2, start, 270);
        }

        // Texto de estado
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.setColor(etapa == Etapa.COMPLETO ? VERDE : GRIS_TXT);
        String estado = switch (etapa) {
            case PROCESANDO  -> "Procesando pedido...";
            case IMPRIMIENDO -> "Imprimiendo recibo...";
            case COMPLETO    -> "Compra completada";
        };
        g.drawString(estado, scrX + 40, scrY + scrH / 2 + 4);

        // Ranura de salida del papel (barra oscura al frente)
        g.setColor(new Color(0x05, 0x05, 0x05));
        g.fillRoundRect(printerX + 16, printerY + printerH - 10, printerW - 32, 6, 4, 4);
    }

    /**
     * Dibuja el papel saliendo de la ranura, con borde dentado.
     */
    private void dibujarPapel(Graphics2D g, int cx, int ranuraY) {
        int paperW = 220;
        int paperX = cx - paperW / 2;

        // Altura total del papel segun numero de lineas
        int lineH    = 18;
        int padTop   = 48;
        int padBot   = 30;
        int fullH    = padTop + lineas.length * lineH + padBot;

        // Cuanto se ve segun el avance (efecto de salida)
        int visibleH = (int) (fullH * avance);
        if (visibleH < 2) return;

        // El papel aparece desde la ranura hacia abajo
        int paperY = ranuraY;

        // Clip para que el papel "nazca" de la ranura
        Shape oldClip = g.getClip();
        g.setClip(paperX - 10, paperY, paperW + 20, visibleH + 20);

        // Cuerpo del papel
        g.setColor(PAPEL);
        g.fillRect(paperX, paperY, paperW, visibleH);

        // Sombra lateral sutil
        g.setColor(new Color(0, 0, 0, 30));
        g.drawRect(paperX, paperY, paperW, visibleH);

        // Borde dentado inferior (zig-zag) en el extremo visible
        int teeth   = 22;
        int toothW  = paperW / teeth;
        int toothH  = 6;
        int zig     = paperY + visibleH;
        GeneralPath path = new GeneralPath();
        path.moveTo(paperX, zig);
        for (int i = 0; i < teeth; i++) {
            int x1 = paperX + i * toothW + toothW / 2;
            int x2 = paperX + (i + 1) * toothW;
            path.lineTo(x1, zig + toothH);
            path.lineTo(x2, zig);
        }
        g.setColor(PAPEL);
        g.fill(path);

        // ── Contenido del recibo ──────────────────────────────────────────────
        g.setColor(TINTA);
        g.setFont(new Font("Monospaced", Font.BOLD, 14));
        FontMetrics fmT = g.getFontMetrics();
        int tW = fmT.stringWidth(titulo);
        g.drawString(titulo, cx - tW / 2, paperY + 24);

        g.setFont(new Font("Monospaced", Font.PLAIN, 11));
        g.setColor(new Color(0x55, 0x55, 0x55));
        String sub = "* Tu entrada de cine *";
        int sW = g.getFontMetrics().stringWidth(sub);
        g.drawString(sub, cx - sW / 2, paperY + 40);

        // Lineas de la factura
        g.setColor(TINTA);
        g.setFont(new Font("Monospaced", Font.PLAIN, 12));
        int y = paperY + padTop + 12;
        for (String linea : lineas) {
            g.drawString(linea, paperX + 14, y);
            y += lineH;
        }

        g.setClip(oldClip);
    }
}
