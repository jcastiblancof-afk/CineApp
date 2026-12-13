/**
 * Clase Pelicula - representa una película en cartelera.
 */
public class Pelicula {
    private String titulo;
    private String genero;
    private int    duracionMin;
    private String clasificacion;  // "G", "PG", "PG-13", "R"

    public Pelicula(String titulo, String genero, int duracionMin, String clasificacion) {
        this.titulo        = titulo;
        this.genero        = genero;
        this.duracionMin   = duracionMin;
        this.clasificacion = clasificacion.toUpperCase();
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getTitulo()        { return titulo;        }
    public String getGenero()        { return genero;        }
    public int    getDuracionMin()   { return duracionMin;   }
    public String getClasificacion() { return clasificacion; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setTitulo(String titulo)               { this.titulo = titulo;               }
    public void setClasificacion(String clasificacion) { this.clasificacion = clasificacion; }

    @Override
    public String toString() {
        return String.format("%-30s | Genero: %-10s | %d min | Clasificacion: %s",
                titulo, genero, duracionMin, clasificacion);
    }
}
