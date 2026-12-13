package modelo;

/**
 * Clase Asiento — representa una posicion en la sala.
 * Usada en la matriz Asiento[][] de la vista en cuadricula.
 * Estados: LIBRE, OCUPADO, RESERVADO.
 */
public class Asiento {
    public enum Estado { LIBRE, OCUPADO, RESERVADO }

    private int    fila;
    private int    columna;
    private Estado estado;
    private String tipo;   // "GENERAL", "PREFERENCIAL", "VIP"

    public Asiento(int fila, int columna, String tipo) {
        this.fila    = fila;
        this.columna = columna;
        this.tipo    = tipo.toUpperCase();
        this.estado  = Estado.LIBRE;
    }

    public boolean ocupar() {
        if (estado == Estado.LIBRE) { estado = Estado.OCUPADO; return true; }
        return false;
    }

    public boolean reservar() {
        if (estado == Estado.LIBRE) { estado = Estado.RESERVADO; return true; }
        return false;
    }

    public void liberar() { estado = Estado.LIBRE; }

    public boolean estaLibre() { return estado == Estado.LIBRE; }

    public int    getFila()    { return fila;    }
    public int    getColumna() { return columna; }
    public Estado getEstado()  { return estado;  }
    public String getTipo()    { return tipo;    }

    /** Simbolo de 2 chars para dibujar la cuadricula. */
    public String simbolo() {
        switch (estado) {
            case OCUPADO:   return "[X]";
            case RESERVADO: return "[R]";
            default:
                switch (tipo) {
                    case "VIP":          return "[V]";
                    case "PREFERENCIAL": return "[P]";
                    default:             return "[ ]";
                }
        }
    }

    /** Codigo de asiento, ej: "B3" */
    public String codigo() {
        return "" + (char)('A' + fila) + (columna + 1);
    }

    @Override
    public String toString() {
        return String.format("%s-%s", codigo(), estado);
    }
}
