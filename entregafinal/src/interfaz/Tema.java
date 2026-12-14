package interfaz;

import java.awt.Color;
import java.awt.Font;

/**
 * Tema — paleta de colores central de la app (estilo oscuro moderno).
 * Inspirado en una landing page dark con acento verde esmeralda.
 * Centralizar aqui los colores evita repetirlos en cada panel.
 */
public final class Tema {

    private Tema() {}  // clase de utilidad, no se instancia

    // ── Fondos ───────────────────────────────────────────────────────────────
    public static final Color FONDO        = new Color(0x0A, 0x0A, 0x0A);   // casi negro
    public static final Color FONDO_PANEL  = new Color(0x14, 0x14, 0x14);   // panel
    public static final Color FONDO_CARD   = new Color(0x1A, 0x1A, 0x1A);   // tarjeta
    public static final Color BORDE        = new Color(0x2A, 0x2A, 0x2A);   // borde sutil

    // ── Acento (verde esmeralda) ──────────────────────────────────────────────
    public static final Color VERDE        = new Color(0x2E, 0xCC, 0x87);
    public static final Color VERDE_OSCURO = new Color(0x1F, 0x9D, 0x66);
    public static final Color VERDE_SUAVE  = new Color(0x1A, 0x3A, 0x2C);   // fondo verde tenue

    // ── Texto ──────────────────────────────────────────────────────────────────
    public static final Color TEXTO        = new Color(0xFF, 0xFF, 0xFF);
    public static final Color TEXTO_GRIS   = new Color(0xA0, 0xA0, 0xA0);
    public static final Color TEXTO_TENUE  = new Color(0x6A, 0x6A, 0x6A);

    // ── Estados de asiento ──────────────────────────────────────────────────────
    public static final Color ASIENTO_GENERAL      = new Color(0x2A, 0x2A, 0x2A);
    public static final Color ASIENTO_PREFERENCIAL = new Color(0x26, 0x42, 0x5A);
    public static final Color ASIENTO_VIP          = new Color(0x4A, 0x3C, 0x1A);
    public static final Color ASIENTO_OCUPADO      = new Color(0xC0, 0x39, 0x2B);
    public static final Color ASIENTO_RESERVADO    = new Color(0xD3, 0x8B, 0x24);

    // ── Fuentes ──────────────────────────────────────────────────────────────────
    public static final Font FUENTE_TITULO  = new Font("SansSerif", Font.BOLD, 24);
    public static final Font FUENTE_SUBTIT   = new Font("SansSerif", Font.BOLD, 16);
    public static final Font FUENTE_NORMAL   = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FUENTE_BOLD     = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FUENTE_MONO     = new Font("Monospaced", Font.PLAIN, 13);
    public static final Font FUENTE_GRANDE   = new Font("SansSerif", Font.BOLD, 28);
}
