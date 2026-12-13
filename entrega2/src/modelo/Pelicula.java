package modelo;

/**
 * Clase Pelicula - igual que Entrega 1, ahora en paquete modelo.
 */
public class Pelicula {
    private String titulo;
    private String genero;
    private int    duracionMin;
    private String clasificacion;

    public Pelicula(String titulo, String genero, int duracionMin, String clasificacion) {
        this.titulo        = titulo;
        this.genero        = genero;
        this.duracionMin   = duracionMin;
        this.clasificacion = clasificacion.toUpperCase();
    }

    public String getTitulo()        { return titulo;        }
    public String getGenero()        { return genero;        }
    public int    getDuracionMin()   { return duracionMin;   }
    public String getClasificacion() { return clasificacion; }
    public void   setTitulo(String t){ this.titulo = t;      }

    @Override
    public String toString() {
        return String.format("%-32s | %-10s | %d min | %s",
                titulo, genero, duracionMin, clasificacion);
    }
}
