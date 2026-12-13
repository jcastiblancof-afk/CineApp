/**
 * Clase Sala - representa una sala fisica del cine.
 * Capacidad maxima fija; sin arreglos (Entrega 1).
 */
public class Sala {
    private int    numero;
    private int    capacidad;
    private String tipo;         // "2D", "3D", "IMAX"
    private int    asientosOcupados;

    public Sala(int numero, int capacidad, String tipo) {
        this.numero          = numero;
        this.capacidad       = capacidad;
        this.tipo            = tipo.toUpperCase();
        this.asientosOcupados = 0;
    }

    // ── Negocio ───────────────────────────────────────────────────────────────
    public boolean ocuparAsiento() {
        if (asientosOcupados < capacidad) {
            asientosOcupados++;
            return true;
        }
        return false;
    }

    public void liberarAsiento() {
        if (asientosOcupados > 0) asientosOcupados--;
    }

    public boolean estaDisponible() {
        return asientosOcupados < capacidad;
    }

    public int getAsientosLibres() {
        return capacidad - asientosOcupados;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getNumero()          { return numero;          }
    public int    getCapacidad()       { return capacidad;       }
    public String getTipo()            { return tipo;            }
    public int    getAsientosOcupados(){ return asientosOcupados; }

    @Override
    public String toString() {
        return String.format("Sala %d | Tipo: %-4s | Capacidad: %d | Libres: %d",
                numero, tipo, capacidad, getAsientosLibres());
    }
}
