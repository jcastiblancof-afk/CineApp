package modelo;

/**
 * Reserva — segunda clase que implementa Facturable.
 * Permite reservar asientos pagando solo el 20% por adelantado.
 */
public class Reserva implements Facturable {
    private int     id;
    private Cliente cliente;
    private Funcion funcion;
    private String  asiento;
    private double  montoReserva;
    private boolean confirmada;

    public Reserva(int id, Cliente cliente, Funcion funcion,
                   String asiento, double montoReserva) {
        this.id           = id;
        this.cliente      = cliente;
        this.funcion      = funcion;
        this.asiento      = asiento;
        this.montoReserva = montoReserva;
        this.confirmada   = false;
    }

    public void confirmar() { this.confirmada = true; }

    // ── Facturable ────────────────────────────────────────────────────────────
    @Override
    public double calcularTotal() { return montoReserva; }

    @Override
    public String generarResumen() {
        return String.format("Reserva #%03d | %s | %s | Asiento %s | Pago: $%,.0f | %s",
                id, cliente.getNombre(), funcion.getPelicula().getTitulo(),
                asiento, montoReserva, confirmada ? "CONFIRMADA" : "PENDIENTE");
    }

    public int     getId()           { return id;         }
    public Cliente getCliente()      { return cliente;    }
    public Funcion getFuncion()      { return funcion;    }
    public String  getAsiento()      { return asiento;    }
    public boolean isConfirmada()    { return confirmada; }

    @Override
    public String toString() { return generarResumen(); }
}
