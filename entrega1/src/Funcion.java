/**
 * Clase Funcion - une una Pelicula con una Sala en un horario dado.
 * Demuestra relacion entre objetos (Entrega 1).
 */
public class Funcion {
    private int     id;
    private Pelicula pelicula;
    private Sala     sala;
    private String   horario;    // ej: "14:30"
    private String   fecha;      // ej: "2026-12-13"
    private boolean  activa;

    public Funcion(int id, Pelicula pelicula, Sala sala, String horario, String fecha) {
        this.id       = id;
        this.pelicula = pelicula;
        this.sala     = sala;
        this.horario  = horario;
        this.fecha    = fecha;
        this.activa   = true;
    }

    // ── Negocio ───────────────────────────────────────────────────────────────
    public boolean hayLugares() {
        return sala.estaDisponible();
    }

    public boolean reservarAsiento() {
        return sala.ocuparAsiento();
    }

    public void cancelar() {
        activa = false;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int      getId()       { return id;       }
    public Pelicula getPelicula() { return pelicula; }
    public Sala     getSala()     { return sala;     }
    public String   getHorario()  { return horario;  }
    public String   getFecha()    { return fecha;    }
    public boolean  isActiva()    { return activa;   }

    @Override
    public String toString() {
        return String.format("[F%02d] %s | %s %s | %s | Libres: %d",
                id, pelicula.getTitulo(), fecha, horario,
                sala.getTipo(), sala.getAsientosLibres());
    }
}
