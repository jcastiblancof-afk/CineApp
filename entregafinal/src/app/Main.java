package app;

import com.formdev.flatlaf.FlatDarkLaf;
import interfaz.Tema;
import interfaz.VentanaPrincipal;
import persistencia.Archivos;
import servicio.TaquillaService;

import javax.swing.*;

/**
 * Main — punto de entrada de la Entrega Final.
 * Activa FlatLaf (tema oscuro) con acentos verde esmeralda, carga datos
 * y abre la ventana principal.
 */
public class Main {
    public static void main(String[] args) {
        // ── Tema oscuro moderno con FlatLaf ──────────────────────────────────
        try {
            FlatDarkLaf.setup();
            // Personalizar colores clave hacia la paleta verde esmeralda
            UIManager.put("Component.focusColor",        Tema.VERDE);
            UIManager.put("Component.focusWidth",        1);
            UIManager.put("Component.arc",               12);   // bordes redondeados
            UIManager.put("Button.arc",                  20);
            UIManager.put("TextComponent.arc",           10);
            UIManager.put("ProgressBar.arc",             12);

            UIManager.put("Panel.background",            Tema.FONDO);
            UIManager.put("TabbedPane.background",       Tema.FONDO);
            UIManager.put("TabbedPane.selectedBackground", Tema.FONDO_PANEL);
            UIManager.put("TabbedPane.underlineColor",   Tema.VERDE);
            UIManager.put("TabbedPane.focusColor",       Tema.VERDE_SUAVE);
            UIManager.put("TabbedPane.hoverColor",       Tema.FONDO_CARD);

            UIManager.put("Table.background",            Tema.FONDO_PANEL);
            UIManager.put("Table.gridColor",             Tema.BORDE);
            UIManager.put("Table.selectionBackground",   Tema.VERDE_SUAVE);
            UIManager.put("Table.selectionForeground",   Tema.VERDE);
            UIManager.put("TableHeader.background",       Tema.FONDO_CARD);
            UIManager.put("TableHeader.foreground",       Tema.VERDE);

            UIManager.put("TextField.background",        Tema.FONDO_CARD);
            UIManager.put("ComboBox.background",         Tema.FONDO_CARD);
            UIManager.put("Spinner.background",          Tema.FONDO_CARD);
            UIManager.put("TextArea.background",         Tema.FONDO_PANEL);

            UIManager.put("ScrollPane.background",       Tema.FONDO);
            UIManager.put("Viewport.background",         Tema.FONDO_PANEL);

            UIManager.put("TitledBorder.titleColor",     Tema.TEXTO_GRIS);
        } catch (Exception e) {
            // Si FlatLaf no carga, usar look del sistema
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
        }

        SwingUtilities.invokeLater(() -> {
            TaquillaService srv = new TaquillaService();

            // Cargar datos persistidos; si no existen, cargar ejemplo
            java.io.File f = new java.io.File("datos/peliculas.csv");
            if (f.exists()) {
                Archivos.cargar(srv);
            } else {
                srv.inicializarDatos();
            }

            // Splash animado de arranque, luego abre la ventana principal
            interfaz.Splash splash = new interfaz.Splash();
            splash.mostrar(() -> {
                VentanaPrincipal ventana = new VentanaPrincipal(srv);
                ventana.setVisible(true);
            });
        });
    }
}
