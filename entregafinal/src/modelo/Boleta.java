package modelo;

/**
 * Clase abstracta Boleta que implementa Facturable.
 * Subclases: BoletaGeneral, BoletaPreferencial, BoletaVIP.
 */
public abstract class Boleta implements Facturable {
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

    public abstract double calcularPrecio();
    public abstract String getTipo();

    // ── Facturable ────────────────────────────────────────────────────────────
    @Override
    public double calcularTotal() { return calcularPrecio(); }

    @Override
    public String generarResumen() {
        return String.format("Boleta #%03d | %s | %s | Asiento %s | $%,.0f",
                numero, getTipo(), funcion.getPelicula().getTitulo(),
                asiento, calcularPrecio());
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int     getNumero()  { return numero;  }
    public String  getAsiento() { return asiento; }
    public Funcion getFuncion() { return funcion; }
    public Cliente getCliente() { return cliente; }

    @Override
    public String toString() { return generarResumen(); }
}
