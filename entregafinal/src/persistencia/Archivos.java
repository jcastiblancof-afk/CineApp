package persistencia;

import modelo.*;
import servicio.TaquillaService;

import java.io.*;
import java.util.ArrayList;

/**
 * Archivos — carga y guarda datos en CSV para persistencia entre sesiones.
 * Al abrir la app se leen los archivos; al cerrar se escriben.
 */
public class Archivos {

    private static final String DIR        = "datos/";
    private static final String PELICULAS  = DIR + "peliculas.csv";
    private static final String CLIENTES   = DIR + "clientes.csv";
    private static final String FUNCIONES  = DIR + "funciones.csv";
    private static final String BOLETAS    = DIR + "boletas.csv";
    private static final String ASIENTOS   = DIR + "asientos.csv";

    // ── Guardar ───────────────────────────────────────────────────────────────
    public static void guardar(TaquillaService srv) {
        new File(DIR).mkdirs();
        guardarPeliculas(srv);
        guardarClientes(srv);
        guardarFunciones(srv);
        guardarBoletas(srv);
        guardarAsientos(srv);
    }

    private static void guardarPeliculas(TaquillaService srv) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PELICULAS))) {
            for (Pelicula p : srv.getPeliculas()) {
                pw.println(p.getTitulo() + ";" + p.getGenero() + ";" +
                           p.getDuracionMin() + ";" + p.getClasificacion());
            }
        } catch (IOException e) { System.err.println("Error guardando peliculas: " + e.getMessage()); }
    }

    private static void guardarClientes(TaquillaService srv) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CLIENTES))) {
            for (Cliente c : srv.getClientes()) {
                pw.println(c.getNombre() + ";" + c.getCedula() + ";" +
                           c.isEstudiante() + ";" + c.getPuntos() + ";" + c.getTotalGastado());
            }
        } catch (IOException e) { System.err.println("Error guardando clientes: " + e.getMessage()); }
    }

    private static void guardarFunciones(TaquillaService srv) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FUNCIONES))) {
            for (Funcion f : srv.getFunciones()) {
                pw.println(f.getId() + ";" + f.getPelicula().getTitulo() + ";" +
                           f.getNumeroSala() + ";" + f.getTipoSala() + ";" +
                           f.getHorario() + ";" + f.getFecha() + ";" + f.isActiva());
            }
        } catch (IOException e) { System.err.println("Error guardando funciones: " + e.getMessage()); }
    }

    private static void guardarBoletas(TaquillaService srv) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BOLETAS))) {
            for (Boleta b : srv.getBoletas()) {
                pw.println(b.getNumero() + ";" + b.getTipo() + ";" +
                           b.getAsiento() + ";" + b.calcularPrecio() + ";" +
                           b.getFuncion().getId() + ";" + b.getCliente().getCedula());
            }
        } catch (IOException e) { System.err.println("Error guardando boletas: " + e.getMessage()); }
    }

    private static void guardarAsientos(TaquillaService srv) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ASIENTOS))) {
            Asiento[][] sala = srv.getSala();
            for (int f = 0; f < sala.length; f++) {
                for (int c = 0; c < sala[f].length; c++) {
                    pw.println(f + ";" + c + ";" + sala[f][c].getEstado());
                }
            }
        } catch (IOException e) { System.err.println("Error guardando asientos: " + e.getMessage()); }
    }

    // ── Cargar ────────────────────────────────────────────────────────────────
    public static void cargar(TaquillaService srv) {
        cargarPeliculas(srv);
        cargarClientes(srv);
        cargarFunciones(srv);
        cargarAsientos(srv);
        // Las boletas se recargan al abrir (simplificado)
    }

    private static void cargarPeliculas(TaquillaService srv) {
        File f = new File(PELICULAS);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] t = linea.split(";");
                if (t.length == 4)
                    srv.agregarPelicula(new Pelicula(t[0], t[1], Integer.parseInt(t[2]), t[3]));
            }
        } catch (IOException e) { System.err.println("Error cargando peliculas: " + e.getMessage()); }
    }

    private static void cargarClientes(TaquillaService srv) {
        File f = new File(CLIENTES);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] t = linea.split(";");
                if (t.length == 5) {
                    Cliente c = new Cliente(t[0], t[1], Boolean.parseBoolean(t[2]));
                    c.setPuntos(Integer.parseInt(t[3]));
                    c.setTotalGastado(Double.parseDouble(t[4]));
                    srv.agregarCliente(c);
                }
            }
        } catch (IOException e) { System.err.println("Error cargando clientes: " + e.getMessage()); }
    }

    private static void cargarFunciones(TaquillaService srv) {
        File f = new File(FUNCIONES);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] t = linea.split(";");
                if (t.length == 7) {
                    Pelicula p = srv.buscarPeliculaPorTitulo(t[1]);
                    if (p != null) {
                        Funcion fun = new Funcion(Integer.parseInt(t[0]),
                                p, Integer.parseInt(t[2]), t[3], t[4], t[5]);
                        fun.setActiva(Boolean.parseBoolean(t[6]));
                        srv.agregarFuncion(fun);
                    }
                }
            }
        } catch (IOException e) { System.err.println("Error cargando funciones: " + e.getMessage()); }
    }

    private static void cargarAsientos(TaquillaService srv) {
        File f = new File(ASIENTOS);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] t = linea.split(";");
                if (t.length == 3) {
                    int fila = Integer.parseInt(t[0]);
                    int col  = Integer.parseInt(t[1]);
                    Asiento.Estado est = Asiento.Estado.valueOf(t[2]);
                    Asiento a = srv.getAsiento(fila, col);
                    if (a != null) a.setEstado(est);
                }
            }
        } catch (IOException e) { System.err.println("Error cargando asientos: " + e.getMessage()); }
    }
}
