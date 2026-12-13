/**
 * Clase Cliente - representa al comprador de boletas.
 * Lleva acumulado de puntos (funcionalidad opcional: cliente frecuente).
 */
public class Cliente {
    private String nombre;
    private String cedula;
    private boolean esEstudiante;
    private int    puntos;         // cliente frecuente
    private double totalGastado;

    public Cliente(String nombre, String cedula, boolean esEstudiante) {
        this.nombre      = nombre;
        this.cedula      = cedula;
        this.esEstudiante = esEstudiante;
        this.puntos      = 0;
        this.totalGastado = 0;
    }

    // ── Negocio ───────────────────────────────────────────────────────────────
    /**
     * Acumula puntos: 1 punto por cada $5.000 gastados.
     * Con 10 puntos obtiene un descuento de $5.000 en la proxima compra.
     */
    public void acumularGasto(double monto) {
        totalGastado += monto;
        int puntosNuevos = (int)(monto / 5000);
        puntos += puntosNuevos;
    }

    public boolean puedeRedimirPuntos() {
        return puntos >= 10;
    }

    public double redimirPuntos() {
        if (puedeRedimirPuntos()) {
            puntos -= 10;
            return 5000.0;   // descuento fijo de $5.000
        }
        return 0;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String  getNombre()       { return nombre;       }
    public String  getCedula()       { return cedula;       }
    public boolean isEstudiante()    { return esEstudiante; }
    public int     getPuntos()       { return puntos;       }
    public double  getTotalGastado() { return totalGastado; }

    // ── Setters ───────────────────────────────────────────────────────────────
    public void setNombre(String nombre)         { this.nombre = nombre; }
    public void setEsEstudiante(boolean est)     { this.esEstudiante = est; }

    @Override
    public String toString() {
        String tipo = esEstudiante ? "Estudiante" : "Regular";
        return String.format("%s (%s) | Tipo: %-10s | Puntos: %d | Gastado: $%,.0f",
                nombre, cedula, tipo, puntos, totalGastado);
    }
}
