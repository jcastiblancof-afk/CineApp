package modelo;

/**
 * Clase Funcion — igual que E1, ahora en paquete modelo.
 * La sala ya no tiene asientosOcupados sueltos: la cuadricula esta en Taquilla.
 */
public class Funcion {
    private int      id;
    private Pelicula pelicula;
    private int      numeroSala;
    private String   tipoSala;
    private String   horario;
    private String   fecha;
    private boolean  activa;

    public Funcion(int id, Pelicula pelicula, int numeroSala,
                   String tipoSala, String horario, String fecha) {
        this.id         = id;
        this.pelicula   = pelicula;
        this.numeroSala = numeroSala;
        this.tipoSala   = tipoSala.toUpperCase();
        this.horario    = horario;
        this.fecha      = fecha;
        this.activa     = true;
    }

    public int      getId()          { return id;         }
    public Pelicula getPelicula()    { return pelicula;   }
    public int      getNumeroSala()  { return numeroSala; }
    public String   getTipoSala()    { return tipoSala;   }
    public String   getHorario()     { return horario;    }
    public String   getFecha()       { return fecha;      }
    public boolean  isActiva()       { return activa;     }
    public void     cancelar()       { activa = false;    }

    @Override
    public String toString() {
        return String.format("[F%02d] %-32s | Sala %d %-4s | %s %s",
                id, pelicula.getTitulo(), numeroSala, tipoSala, fecha, horario);
    }
}
