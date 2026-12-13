package app;

import interfaz.VentanaPrincipal;
import persistencia.Archivos;
import servicio.TaquillaService;

import javax.swing.*;

/**
 * Main — punto de entrada de la Entrega Final.
 * Carga datos, abre la ventana principal.
 */
public class Main {
    public static void main(String[] args) {
        // Estilo del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            TaquillaService srv = new TaquillaService();

            // Intentar cargar datos persistidos; si no existen, cargar datos de ejemplo
            java.io.File f = new java.io.File("datos/peliculas.csv");
            if (f.exists()) {
                Archivos.cargar(srv);
            } else {
                srv.inicializarDatos();
            }

            VentanaPrincipal ventana = new VentanaPrincipal(srv);
            ventana.setVisible(true);
        });
    }
}
