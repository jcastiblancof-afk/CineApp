package servicio;

import modelo.*;

/**
 * Servicio Taquilla — gestiona el catalogo polimórfico de boletas,
 * la cuadricula de asientos y las ventas del dia.
 *
 * Catalogo polimórfico: Boleta[] donde cada elemento puede ser
 * BoletaGeneral, BoletaPreferencial o BoletaVIP.
 * Al recorrer el arreglo y llamar b.calcularPrecio(), cada boleta
 * responde segun su tipo sin necesidad de if/instanceof.
 *
 * Vista en cuadricula: Asiento[filas][columnas] que representa la sala.
 */
public class Taquilla {

    // ── Catalogo de peliculas (arreglo fijo - sin ArrayList) ─────────────────
    private Pelicula[] peliculas;
    private int        numPeliculas;

    // ── Funciones ────────────────────────────────────────────────────────────
    private Funcion[]  funciones;
    private int        numFunciones;

    // ── Catalogo polimórfico de boletas ───────────────────────────────────────
    private Boleta[]   boletas;
    private int        numBoletas;

    // ── Vista en cuadricula: sala principal ──────────────────────────────────
    private Asiento[][] sala;   // 6 filas x 10 columnas = 60 asientos

    // ── Acumuladores ─────────────────────────────────────────────────────────
    private double totalRecaudado;
    private int    contadorBoletas;

    public Taquilla() {
        peliculas       = new Pelicula[20];
        funciones       = new Funcion[20];
        boletas         = new Boleta[200];
        numPeliculas    = 0;
        numFunciones    = 0;
        numBoletas      = 0;
        totalRecaudado  = 0;
        contadorBoletas = 1;

        // Inicializar sala: filas A-F, columnas 1-10
        // Filas E-F son VIP, C-D Preferencial, A-B General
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

        cargarDatosIniciales();
    }

    // ── Datos de ejemplo ──────────────────────────────────────────────────────
    private void cargarDatosIniciales() {
        agregarPelicula(new Pelicula("Avengers: Secret Wars",    "Accion",    148, "PG-13"));
        agregarPelicula(new Pelicula("El Laberinto del Fauno 2", "Fantasia",  112, "R"));
        agregarPelicula(new Pelicula("Intensamente 3",           "Animacion",  95, "G"));
        agregarPelicula(new Pelicula("John Wick 5",              "Accion",    127, "R"));
        agregarPelicula(new Pelicula("Moana 2",                  "Animacion", 100, "G"));

        agregarFuncion(new Funcion(1, peliculas[0], 1, "2D",   "14:00", "2026-12-13"));
        agregarFuncion(new Funcion(2, peliculas[1], 2, "3D",   "16:30", "2026-12-13"));
        agregarFuncion(new Funcion(3, peliculas[2], 3, "IMAX", "18:00", "2026-12-13"));
        agregarFuncion(new Funcion(4, peliculas[3], 1, "2D",   "20:00", "2026-12-13"));
        agregarFuncion(new Funcion(5, peliculas[4], 2, "3D",   "11:00", "2026-12-13"));
    }

    // ── Gestion de peliculas ──────────────────────────────────────────────────
    public void agregarPelicula(Pelicula p) {
        if (numPeliculas < peliculas.length) peliculas[numPeliculas++] = p;
    }

    public Pelicula[] getPeliculas() { return peliculas; }
    public int        getNumPeliculas() { return numPeliculas; }

    /** Busca peliculas cuyo titulo contiene el texto (sin importar mayusculas). */
    public void buscarPelicula(String texto) {
        System.out.println("  Resultados para \"" + texto + "\":");
        boolean encontrado = false;
        for (int i = 0; i < numPeliculas; i++) {
            if (peliculas[i].getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                System.out.println("  [" + i + "] " + peliculas[i]);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("  No se encontraron peliculas.");
    }

    // ── Gestion de funciones ──────────────────────────────────────────────────
    public void agregarFuncion(Funcion f) {
        if (numFunciones < funciones.length) funciones[numFunciones++] = f;
    }

    public Funcion[]  getFunciones()    { return funciones;    }
    public int        getNumFunciones() { return numFunciones; }

    public Funcion getFuncionPorId(int id) {
        for (int i = 0; i < numFunciones; i++) {
            if (funciones[i].getId() == id) return funciones[i];
        }
        return null;
    }

    // ── Venta polimórfica ─────────────────────────────────────────────────────
    /**
     * Crea la boleta segun el tipo indicado.
     * El arreglo boletas[] es polimórfico: guarda la clase abstracta Boleta,
     * pero cada objeto es BoletaGeneral, BoletaPreferencial o BoletaVIP.
     */
    public Boleta venderBoleta(int tipoBoleta, int fila, int col,
                                Funcion funcion, Cliente cliente) {
        // Validar asiento
        if (fila < 0 || fila >= 6 || col < 0 || col >= 10) {
            System.out.println("  ✗ Posicion invalida.");
            return null;
        }
        Asiento asiento = sala[fila][col];
        if (!asiento.estaLibre()) {
            System.out.println("  ✗ El asiento " + asiento.codigo() + " no esta disponible.");
            return null;
        }
        // Validar clasificacion R
        if (funcion.getPelicula().getClasificacion().equals("R") && cliente.isEstudiante()) {
            System.out.println("  ✗ Pelicula R no disponible con descuento estudiantil.");
            return null;
        }

        asiento.ocupar();
        Boleta b;
        switch (tipoBoleta) {
            case 2 -> b = new BoletaPreferencial(contadorBoletas++, asiento.codigo(),
                                                  funcion, cliente, true);
            case 3 -> b = new BoletaVIP(contadorBoletas++, asiento.codigo(),
                                         funcion, cliente, false);
            case 4 -> b = new BoletaVIP(contadorBoletas++, asiento.codigo(),
                                         funcion, cliente, true);
            default -> b = new BoletaGeneral(contadorBoletas++, asiento.codigo(),
                                              funcion, cliente);
        }

        boletas[numBoletas++] = b;
        cliente.acumularGasto(b.calcularPrecio());
        totalRecaudado += b.calcularPrecio();
        return b;
    }

    // ── Catalogo polimórfico: listar todas las boletas ────────────────────────
    /**
     * Recorre el arreglo polimórfico y llama calcularPrecio() en cada boleta
     * sin preguntar por el tipo. Esto es polimorfismo en accion.
     */
    public void listarBoletas() {
        if (numBoletas == 0) {
            System.out.println("  No hay boletas vendidas aun.");
            return;
        }
        System.out.printf("  %-60s %s%n", "Boleta", "Precio");
        System.out.println("  " + "─".repeat(70));
        for (int i = 0; i < numBoletas; i++) {
            // calcularPrecio() se resuelve en tiempo de ejecucion segun la subclase
            System.out.printf("  %-60s $%,.0f%n",
                    boletas[i].toString(), boletas[i].calcularPrecio());
        }
        System.out.printf("%n  TOTAL RECAUDADO: $%,.0f%n", totalRecaudado);
    }

    // ── Vista en cuadricula ───────────────────────────────────────────────────
    public void dibujarSala() {
        System.out.println("\n  ══════════ SALA PRINCIPAL ══════════");
        System.out.println("          PANTALLA                    ");
        System.out.println("  ════════════════════════════════════");
        System.out.print("     ");
        for (int c = 0; c < 10; c++) System.out.printf(" %-3d", c + 1);
        System.out.println();
        for (int f = 0; f < 6; f++) {
            System.out.printf("  %c  ", 'A' + f);
            for (int c = 0; c < 10; c++) {
                System.out.print(sala[f][c].simbolo());
            }
            // Leyenda al lado
            if (f == 0) System.out.print("   [ ] = Libre General");
            if (f == 2) System.out.print("   [P] = Libre Preferencial");
            if (f == 4) System.out.print("   [V] = Libre VIP");
            if (f == 5) System.out.print("   [X] = Ocupado  [R] = Reservado");
            System.out.println();
        }
    }

    public Asiento getAsiento(int fila, int col) {
        if (fila >= 0 && fila < 6 && col >= 0 && col < 10) return sala[fila][col];
        return null;
    }

    public void liberarAsiento(int fila, int col) {
        Asiento a = getAsiento(fila, col);
        if (a != null) a.liberar();
    }

    // ── Cierre del dia ────────────────────────────────────────────────────────
    public void mostrarCierreDia() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║         CIERRE DEL DIA - CINEX       ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf( "║  Boletas vendidas : %-16d  ║%n", numBoletas);
        System.out.printf( "║  Total recaudado  : $%-15,.0f  ║%n", totalRecaudado);
        double prom = numBoletas > 0 ? totalRecaudado / numBoletas : 0;
        System.out.printf( "║  Ticket promedio  : $%-15,.0f  ║%n", prom);
        // Desglose por tipo (polimorfismo: sin instanceof)
        int g = 0, p = 0, v = 0;
        for (int i = 0; i < numBoletas; i++) {
            String t = boletas[i].getTipo();
            if (t.startsWith("VIP"))    v++;
            else if (t.startsWith("PREF") || t.startsWith("PREFER")) p++;
            else g++;
        }
        System.out.printf( "║  General: %d | Preferencial: %d | VIP: %d  ║%n", g, p, v);
        System.out.println("╚══════════════════════════════════════╝");
    }

    public int    getNumBoletas()      { return numBoletas;      }
    public double getTotalRecaudado()  { return totalRecaudado;  }
}
