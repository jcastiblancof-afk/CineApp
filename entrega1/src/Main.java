import java.util.Scanner;

/**
 * CINEX - Sistema de Taquilla
 * Entrega 1 — Mostrador
 * Menu principal con switch que se repite hasta que el usuario decide salir.
 */
public class Main {

    // ── Objetos del sistema (sin arreglos - Entrega 1) ─────────────────────
    static Pelicula p1 = new Pelicula("Avengers: Secret Wars",    "Accion",   148, "PG-13");
    static Pelicula p2 = new Pelicula("El Laberinto del Fauno 2", "Fantasia", 112, "R");
    static Pelicula p3 = new Pelicula("Intensamente 3",           "Animacion", 95, "G");

    static Sala s1 = new Sala(1, 80, "2D");
    static Sala s2 = new Sala(2, 60, "3D");
    static Sala s3 = new Sala(3, 40, "IMAX");

    static Funcion f1 = new Funcion(1, p1, s1, "14:00", "2026-12-13");
    static Funcion f2 = new Funcion(2, p2, s2, "16:30", "2026-12-13");
    static Funcion f3 = new Funcion(3, p3, s3, "18:00", "2026-12-13");

    static Taquilla taquilla = new Taquilla();
    static Scanner  sc       = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      Bienvenido a CINEX - Taquilla       ║");
        System.out.println("╚══════════════════════════════════════════╝");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt("Seleccione: ");
            System.out.println();
            switch (opcion) {
                case 1 -> verCartelera();
                case 2 -> comprarBoleta();
                case 3 -> consultarCliente();
                case 4 -> taquilla.mostrarCierreDia();
                case 0 -> {
                    taquilla.mostrarCierreDia();
                    System.out.println("\nHasta pronto. ¡Disfrute la funcion!");
                }
                default -> System.out.println("  Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    // ── Menu ──────────────────────────────────────────────────────────────────
    static void mostrarMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│          MENU CINEX          │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. Ver cartelera            │");
        System.out.println("│  2. Comprar boleta           │");
        System.out.println("│  3. Consultar cliente        │");
        System.out.println("│  4. Resumen del dia          │");
        System.out.println("│  0. Salir                    │");
        System.out.println("└─────────────────────────────┘");
    }

    // ── Opcion 1: Ver cartelera ───────────────────────────────────────────────
    static void verCartelera() {
        System.out.println("═══════════════ CARTELERA HOY ═══════════════");
        System.out.println("[F1] " + f1);
        System.out.println("[F2] " + f2);
        System.out.println("[F3] " + f3);
        System.out.println("─────────────────────────────────────────────");
        System.out.println("Precios base:");
        System.out.printf("  General      : $%,.0f%n", Taquilla.PRECIO_GENERAL);
        System.out.printf("  Preferencial : $%,.0f%n", Taquilla.PRECIO_PREFERENCIAL);
        System.out.printf("  VIP          : $%,.0f%n", Taquilla.PRECIO_VIP);
        System.out.println("  * 15%% de descuento para estudiantes");
    }

    // ── Opcion 2: Comprar boleta ──────────────────────────────────────────────
    static void comprarBoleta() {
        System.out.println("════ COMPRA DE BOLETA ════");

        // Datos del cliente
        System.out.print("Nombre del cliente     : ");
        String nombre = sc.nextLine().trim();
        System.out.print("Cedula                 : ");
        String cedula = sc.nextLine().trim();
        System.out.print("¿Es estudiante? (s/n)  : ");
        boolean esEst = sc.nextLine().trim().equalsIgnoreCase("s");

        Cliente cliente = new Cliente(nombre, cedula, esEst);

        // Verificar puntos acumulados (cliente frecuente)
        System.out.print("¿Tiene puntos acumulados previos? (s/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
            System.out.print("Ingrese sus puntos: ");
            int puntosAntes = leerIntInline();
            for (int i = 0; i < puntosAntes; i++) cliente.acumularGasto(5000);
        }

        // Seleccion de funcion
        verCartelera();
        int numFuncion = leerInt("Seleccione funcion (1-3): ");
        Funcion funcionElegida;
        switch (numFuncion) {
            case 1 -> funcionElegida = f1;
            case 2 -> funcionElegida = f2;
            default -> { funcionElegida = f3; numFuncion = 3; }
        }

        // Tipo de boleta
        System.out.println("Tipos: 1-GENERAL  2-PREFERENCIAL  3-VIP");
        int tipoNum = leerInt("Tipo de boleta: ");
        String tipo;
        switch (tipoNum) {
            case 2 -> tipo = "PREFERENCIAL";
            case 3 -> tipo = "VIP";
            default -> tipo = "GENERAL";
        }

        System.out.print("Numero de asiento (ej A1, B5): ");
        String asiento = sc.nextLine().trim().toUpperCase();

        // Redimir puntos antes de pagar
        double descuentoPuntos = 0;
        if (cliente.puedeRedimirPuntos()) {
            System.out.println("  ★ Tiene 10+ puntos. Puede canjear $5.000 de descuento.");
            System.out.print("  ¿Desea canjear puntos? (s/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                descuentoPuntos = cliente.redimirPuntos();
            }
        }

        // Vender
        Boleta boleta = taquilla.venderBoleta(tipo, asiento, funcionElegida, cliente);
        if (boleta != null) {
            double precioFinal = boleta.getPrecio() - descuentoPuntos;
            boleta.setPrecio(precioFinal);
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║              BOLETA COMPRADA             ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  " + boleta);
            System.out.printf( "║  Cliente   : %-28s  ║%n", cliente.getNombre());
            if (esEst) System.out.println("║  Descuento estudiante: 15%%              ║");
            if (descuentoPuntos > 0)
                System.out.printf("║  Descuento puntos: -$%-18,.0f  ║%n", descuentoPuntos);
            System.out.printf( "║  TOTAL PAGADO: $%-24,.0f  ║%n", precioFinal);
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.printf("  Puntos acumulados del cliente: %d%n", cliente.getPuntos());
        }
    }

    // ── Opcion 3: Consultar cliente ───────────────────────────────────────────
    static void consultarCliente() {
        System.out.println("════ INFORMACION DE CLIENTE ════");
        System.out.print("Cedula del cliente: ");
        String ced = sc.nextLine().trim();
        // En Entrega 1 no hay colecciones; simulamos con un cliente de ejemplo
        System.out.println("  (En Entrega 1 sin colecciones, se muestra cliente de ejemplo)");
        Cliente ejemplo = new Cliente("Juan Perez", ced, false);
        ejemplo.acumularGasto(50000);
        System.out.println("  " + ejemplo);
    }

    // ── Utilitarios ───────────────────────────────────────────────────────────
    static int leerInt(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print(mensaje);
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    static int leerIntInline() {
        while (!sc.hasNextInt()) sc.next();
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
}
