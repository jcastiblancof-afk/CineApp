package modelo;

public class Cliente {
    private String  nombre;
    private String  cedula;
    private boolean esEstudiante;
    private int     puntos;
    private double  totalGastado;

    public Cliente(String nombre, String cedula, boolean esEstudiante) {
        this.nombre       = nombre;
        this.cedula       = cedula;
        this.esEstudiante = esEstudiante;
        this.puntos       = 0;
        this.totalGastado = 0;
    }

    public void acumularGasto(double monto) {
        totalGastado += monto;
        puntos += (int)(monto / 5000);
    }

    public boolean puedeRedimirPuntos() { return puntos >= 10; }

    public double redimirPuntos() {
        if (puedeRedimirPuntos()) { puntos -= 10; return 5000.0; }
        return 0;
    }

    public String  getNombre()       { return nombre;       }
    public String  getCedula()       { return cedula;       }
    public boolean isEstudiante()    { return esEstudiante; }
    public int     getPuntos()       { return puntos;       }
    public double  getTotalGastado() { return totalGastado; }
    public void    setNombre(String n){ this.nombre = n;    }
    public void    setPuntos(int p)   { this.puntos = p;    }
    public void    setTotalGastado(double t){ this.totalGastado = t; }
    public void    setEsEstudiante(boolean e){ this.esEstudiante = e;}

    @Override
    public String toString() {
        return nombre + " | " + cedula + " | " +
               (esEstudiante ? "Estudiante" : "Regular") +
               " | Pts: " + puntos;
    }
}
