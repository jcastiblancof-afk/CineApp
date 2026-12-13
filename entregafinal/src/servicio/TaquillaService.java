package servicio;

import modelo.*;
import excepciones.*;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * TaquillaService — logica de negocio de la Entrega Final.
 * Usa ArrayList y HashMap donde tiene sentido.
 * La logica esta aqui; la interfaz solo la llama.
 */
public class TaquillaService {

    private ArrayList<Pelicula> peliculas;
    private ArrayList<Funcion>  funciones;
    private ArrayList<Cliente>  clientes;
    private ArrayList<Boleta>   boletas;
    private ArrayList<Reserva>  reservas;

    // Ventas por tipo de boleta (HashMap)
    private HashMap<String, Integer> ventasPorTipo;
    private HashMap<String, Double>  recaudadoPorTipo;

    private Asiento[][] sala;
    private int         contadorBoletas;
    private int         contadorReservas;
    private double      totalRecaudado;

    public TaquillaService() {
        peliculas        = new ArrayList<>();
        funciones        = new ArrayList<>();
        clientes         = new ArrayList<>();
        boletas          = new ArrayList<>();
        reservas         = new ArrayList<>();
        ventasPorTipo    = new HashMap<>();
        recaudadoPorTipo = new HashMap<>();
        contadorBoletas  = 1;
        contadorReservas = 1;
        totalRecaudado   = 0;

        // Sala 6x10
        sala = new Asiento[6][10];
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 10; c++) {
                String tipo;
                if (f >= 4)      tipo = "VIP";
                else if (f >= 2) tipo = "PREFERENCIAL";
                else             tipo = "GENERAL";
                sala[f][c] = new Asiento(f, c, tipo);
            }
        }
    }

    // ── Inicializar datos de ejemplo ──────────────────────────────────────────
    public void inicializarDatos() {
        agregarPelicula(new Pelicula("Avengers: Secret Wars",    "Accion",    148, "PG-13"));
        agregarPelicula(new Pelicula("El Laberinto del Fauno 2", "Fantasia",  112, "R"));
        agregarPelicula(new Pelicula("Intensamente 3",           "Animacion",  95, "G"));
        agregarPelicula(new Pelicula("John Wick 5",              "Accion",    127, "R"));
        agregarPelicula(new Pelicula("Moana 2",                  "Animacion", 100, "G"));

        agregarFuncion(new Funcion(1, peliculas.get(0), 1, "2D",   "14:00", "2026-12-13"));
        agregarFuncion(new Funcion(2, peliculas.get(1), 2, "3D",   "16:30", "2026-12-13"));
        agregarFuncion(new Funcion(3, peliculas.get(2), 3, "IMAX", "18:00", "2026-12-13"));
        agregarFuncion(new Funcion(4, peliculas.get(3), 1, "2D",   "20:00", "2026-12-13"));
        agregarFuncion(new Funcion(5, peliculas.get(4), 2, "3D",   "11:00", "2026-12-13"));
    }

    // ── Peliculas ─────────────────────────────────────────────────────────────
    public void agregarPelicula(Pelicula p) { peliculas.add(p); }

    public ArrayList<Pelicula> getPeliculas() { return peliculas; }

    public Pelicula buscarPeliculaPorTitulo(String titulo) {
        // Lambda para buscar (uso de stream/lambda - Entrega Final)
        return peliculas.stream()
                .filter(p -> p.getTitulo().equalsIgnoreCase(titulo))
                .findFirst().orElse(null);
    }

    /** Busca peliculas cuyo titulo contiene el texto (sin importar mayusculas). */
    public ArrayList<Pelicula> buscarPeliculas(String texto) {
        ArrayList<Pelicula> res = new ArrayList<>();
        // Lambda con forEach
        peliculas.forEach(p -> {
            if (p.getTitulo().toLowerCase().contains(texto.toLowerCase()))
                res.add(p);
        });
        return res;
    }

    // ── Funciones ─────────────────────────────────────────────────────────────
    public void agregarFuncion(Funcion f) { funciones.add(f); }

    public ArrayList<Funcion> getFunciones() { return funciones; }

    public Funcion getFuncionPorId(int id) {
        return funciones.stream().filter(f -> f.getId() == id).findFirst().orElse(null);
    }

    // ── Clientes ──────────────────────────────────────────────────────────────
    public void agregarCliente(Cliente c) { clientes.add(c); }

    public ArrayList<Cliente> getClientes() { return clientes; }

    public Cliente buscarClientePorCedula(String cedula) {
        return clientes.stream()
                .filter(c -> c.getCedula().equalsIgnoreCase(cedula))
                .findFirst().orElse(null);
    }

    // ── Venta de boletas ──────────────────────────────────────────────────────
    /**
     * Vende una boleta con validaciones y excepciones propias.
     * Lanza AsientoOcupadoException si el asiento no esta libre.
     * Lanza FuncionNoDisponibleException si la funcion no esta activa.
     */
    public Boleta venderBoleta(int tipoBoleta, int fila, int col,
                                Funcion funcion, Cliente cliente)
            throws AsientoOcupadoException, FuncionNoDisponibleException {

        if (!funcion.isActiva())
            throw new FuncionNoDisponibleException("la funcion fue cancelada");

        Asiento asiento = sala[fila][col];
        if (!asiento.estaLibre())
            throw new AsientoOcupadoException(asiento.codigo());

        asiento.ocupar();

        Boleta b = switch (tipoBoleta) {
            case 2  -> new BoletaPreferencial(contadorBoletas++, asiento.codigo(), funcion, cliente, true);
            case 3  -> new BoletaVIP(contadorBoletas++, asiento.codigo(), funcion, cliente, false);
            case 4  -> new BoletaVIP(contadorBoletas++, asiento.codigo(), funcion, cliente, true);
            default -> new BoletaGeneral(contadorBoletas++, asiento.codigo(), funcion, cliente);
        };

        boletas.add(b);
        cliente.acumularGasto(b.calcularPrecio());
        totalRecaudado += b.calcularPrecio();

        // Actualizar HashMap de ventas por tipo
        ventasPorTipo.merge(b.getTipo(), 1, Integer::sum);
        recaudadoPorTipo.merge(b.getTipo(), b.calcularPrecio(), Double::sum);

        if (!clientes.contains(cliente)) clientes.add(cliente);

        return b;
    }

    // ── Reservas ──────────────────────────────────────────────────────────────
    public Reserva crearReserva(Cliente cliente, Funcion funcion,
                                 int fila, int col)
            throws AsientoOcupadoException, FuncionNoDisponibleException {

        if (!funcion.isActiva())
            throw new FuncionNoDisponibleException("la funcion fue cancelada");

        Asiento asiento = sala[fila][col];
        if (!asiento.estaLibre())
            throw new AsientoOcupadoException(asiento.codigo());

        asiento.reservar();
        double monto = 14000 * 0.20;  // 20% del precio general
        Reserva r = new Reserva(contadorReservas++, cliente, funcion, asiento.codigo(), monto);
        reservas.add(r);
        return r;
    }

    // ── Sala ──────────────────────────────────────────────────────────────────
    public Asiento[][] getSala()              { return sala;           }
    public Asiento getAsiento(int f, int c)   {
        if (f >= 0 && f < 6 && c >= 0 && c < 10) return sala[f][c];
        return null;
    }

    public void liberarAsiento(int fila, int col) {
        Asiento a = getAsiento(fila, col);
        if (a != null) a.liberar();
    }

    // ── Reportes ──────────────────────────────────────────────────────────────
    public ArrayList<Boleta>  getBoletas()          { return boletas;         }
    public ArrayList<Reserva> getReservas()         { return reservas;        }
    public double             getTotalRecaudado()   { return totalRecaudado;  }
    public int                getNumBoletas()       { return boletas.size();  }

    public HashMap<String, Integer> getVentasPorTipo()    { return ventasPorTipo;    }
    public HashMap<String, Double>  getRecaudadoPorTipo() { return recaudadoPorTipo; }

    public int contarAsientosLibres() {
        int libres = 0;
        for (Asiento[] fila : sala)
            for (Asiento a : fila)
                if (a.estaLibre()) libres++;
        return libres;
    }
}
