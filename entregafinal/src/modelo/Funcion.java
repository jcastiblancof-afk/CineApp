package modelo;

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
    public void     setActiva(boolean a){ this.activa = a;}

    @Override
    public String toString() {
        return "[F" + id + "] " + pelicula.getTitulo() +
               " | Sala " + numeroSala + " " + tipoSala +
               " | " + fecha + " " + horario;
    }
}
