package modelo;

/**
 * Clase abstracta Boleta — jerarquia polimórfica.
 * Subclases: BoletaGeneral, BoletaPreferencial, BoletaVIP.
 * Cada una sobreescribe calcularPrecio() con sus propias reglas.
 */
public abstract class Boleta {
    protected int     numero;
    protected String  asiento;
    protected Funcion funcion;
    protected Cliente cliente;

    public Boleta(int numero, String asiento, Funcion funcion, Cliente cliente) {
        this.numero  = numero;
        this.asiento = asiento;
        this.funcion = funcion;
        this.cliente = cliente;
    }

    /** Cada subclase implementa su propia logica de precio. */
    public abstract double calcularPrecio();

    /** Nombre legible del tipo de boleta. */
    public abstract String getTipo();

    // ── Getters ──────────────────────────────────────────────────────────────
    public int     getNumero()  { return numero;  }
    public String  getAsiento() { return asiento; }
    public Funcion getFuncion() { return funcion; }
    public Cliente getCliente() { return cliente; }

    @Override
    public String toString() {
        return String.format("Boleta #%03d | %-12s | Asiento: %-4s | $%,.0f | %s",
                numero, getTipo(), asiento, calcularPrecio(),
                funcion.getPelicula().getTitulo());
    }
}
