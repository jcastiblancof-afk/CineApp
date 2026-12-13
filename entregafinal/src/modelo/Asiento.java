package modelo;

public class Asiento {
    public enum Estado { LIBRE, OCUPADO, RESERVADO }

    private int    fila;
    private int    columna;
    private Estado estado;
    private String tipo;

    public Asiento(int fila, int columna, String tipo) {
        this.fila    = fila;
        this.columna = columna;
        this.tipo    = tipo.toUpperCase();
        this.estado  = Estado.LIBRE;
    }

    public boolean ocupar() {
        if (estado == Estado.LIBRE) { estado = Estado.OCUPADO; return true; }
        return false;
    }

    public boolean reservar() {
        if (estado == Estado.LIBRE) { estado = Estado.RESERVADO; return true; }
        return false;
    }

    public void liberar() { estado = Estado.LIBRE; }

    public boolean estaLibre() { return estado == Estado.LIBRE; }

    public int    getFila()    { return fila;    }
    public int    getColumna() { return columna; }
    public Estado getEstado()  { return estado;  }
    public String getTipo()    { return tipo;    }
    public void   setEstado(Estado e){ this.estado = e; }

    public String codigo() { return "" + (char)('A' + fila) + (columna + 1); }

    @Override
    public String toString() { return codigo() + "(" + estado + ")"; }
}
