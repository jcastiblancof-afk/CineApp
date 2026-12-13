/**
 * Clase Boleta - representa una boleta vendida en el cine.
 * Tiene relación con Funcion y Cliente.
 */
public class Boleta {
    private int numero;
    private String tipo;       // "GENERAL", "PREFERENCIAL", "VIP"
    private double precio;
    private String asiento;    // ej: "B5"
    private Funcion funcion;
    private Cliente cliente;

    public Boleta(int numero, String tipo, double precio, String asiento, Funcion funcion, Cliente cliente) {
        this.numero    = numero;
        this.tipo      = tipo.toUpperCase();
        this.precio    = precio;
        this.asiento   = asiento;
        this.funcion   = funcion;
        this.cliente   = cliente;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public int    getNumero()  { return numero;  }
    public String getTipo()    { return tipo;    }
    public double getPrecio()  { return precio;  }
    public String getAsiento() { return asiento; }
    public Funcion  getFuncion()  { return funcion;  }
    public Cliente  getCliente()  { return cliente;  }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setPrecio(double precio) { this.precio = precio; }

    @Override
    public String toString() {
        return String.format("Boleta #%03d | %-12s | Asiento: %-4s | $%,.0f | %s",
                numero, tipo, asiento, precio, funcion.getPelicula().getTitulo());
    }
}
