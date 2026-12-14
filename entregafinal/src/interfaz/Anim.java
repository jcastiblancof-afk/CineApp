package interfaz;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.util.function.Consumer;

/**
 * Anim — utilidades de animacion reutilizables basadas en javax.swing.Timer.
 *
 * Swing no trae animaciones; se logran repintando valores interpolados con
 * un Timer que dispara cada ~16 ms (aprox 60 fps). Esta clase centraliza
 * las animaciones comunes (tween, count-up, pulso) para no repetir codigo.
 */
public final class Anim {

    private Anim() {}

    /** Funcion de suavizado "ease-out": rapido al inicio, lento al final. */
    public static double easeOut(double t) {
        return 1 - Math.pow(1 - t, 3);
    }

    /** Funcion de suavizado "ease-in-out". */
    public static double easeInOut(double t) {
        return t < 0.5 ? 4 * t * t * t : 1 - Math.pow(-2 * t + 2, 3) / 2;
    }

    /**
     * Anima un valor de 0.0 a 1.0 en 'duracionMs' milisegundos.
     * En cada paso llama onUpdate con el progreso suavizado (0..1).
     * Al terminar llama onDone (puede ser null).
     */
    public static Timer tween(int duracionMs, Consumer<Double> onUpdate, Runnable onDone) {
        final long inicio = System.currentTimeMillis();
        Timer t = new Timer(16, null);
        t.addActionListener(e -> {
            long transcurrido = System.currentTimeMillis() - inicio;
            double p = Math.min(1.0, (double) transcurrido / duracionMs);
            onUpdate.accept(easeOut(p));
            if (p >= 1.0) {
                t.stop();
                if (onDone != null) onDone.run();
            }
        });
        t.start();
        return t;
    }

    /**
     * Cuenta de 0 hasta 'valorFinal' animadamente, llamando onUpdate con el
     * valor entero actual. Util para los numeros del dashboard.
     */
    public static Timer countUp(int valorFinal, int duracionMs, Consumer<Integer> onUpdate) {
        return tween(duracionMs,
                p -> onUpdate.accept((int) Math.round(valorFinal * p)),
                () -> onUpdate.accept(valorFinal));
    }

    /**
     * Cuenta animada para valores double (ej. dinero).
     */
    public static Timer countUpDouble(double valorFinal, int duracionMs, Consumer<Double> onUpdate) {
        return tween(duracionMs,
                p -> onUpdate.accept(valorFinal * p),
                () -> onUpdate.accept(valorFinal));
    }

    /**
     * Mezcla dos colores segun t (0 = c1, 1 = c2).
     */
    public static Color mezclar(Color c1, Color c2, double t) {
        t = Math.max(0, Math.min(1, t));
        int r = (int) (c1.getRed()   + (c2.getRed()   - c1.getRed())   * t);
        int g = (int) (c1.getGreen() + (c2.getGreen() - c1.getGreen()) * t);
        int b = (int) (c1.getBlue()  + (c2.getBlue()  - c1.getBlue())  * t);
        return new Color(r, g, b);
    }

    /**
     * Hace un fade-in de opacidad sobre un JComponent usando un valor alpha
     * que el propio componente debe leer al pintar. Como atajo, aqui movemos
     * la ventana con un leve desplazamiento no es posible por componente,
     * asi que exponemos el tween para que el componente lo use.
     */
    public static void fadeIn(JComponent comp, int duracionMs) {
        comp.setVisible(true);
        // El fade real lo maneja cada panel con su propio alpha; este helper
        // simplemente fuerza un repintado progresivo.
        tween(duracionMs, p -> comp.repaint(), null);
    }
}
