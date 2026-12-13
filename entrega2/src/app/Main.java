package app;

import modelo.*;
import servicio.Taquilla;
import java.util.Scanner;

/**
 * CINEX — Sistema de Taquilla
 * Entrega 2 — Catalogo
 * Menu principal organizado en paquetes app / modelo / servicio.
 */
public class Main {

    static Taquilla taquilla = new Taquilla();
    static Scanner  sc       = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║      Bienvenido a CINEX - Sistema          ║");
        System.out.println("║      Programacion Orientada a Objetos      ║");
        System.out.println("╚════════════════════════════════════════════╝");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt("Seleccione: ");
            System.out.println();
            switch (opcion) {
                case 1 -> verCartelera();
                case 2 -> buscarPelicula();
                case 3 -> verFunciones();
                case 4 -> comprarBoleta();
                case 5 -> taquilla.dibujarSala();
                case 6 -> gestionarAsiento();
                case 7 -> taquilla.listarBoletas();
                case 8 -> taquilla.mostrarCierreDia();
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
        System.out.println("\n┌──────────────────────────────────┐");
        System.out.println("│           MENU CINEX              │");
        System.out.println("├──────────────────────────────────┤");
        System.out.println("│  1. Ver cartelera                 │");
        System.out.println("│  2. Buscar pelicula               │");
        System.out.println("│  3. Ver funciones del dia         │");
        System.out.println("│  4. Comprar boleta                │");
        System.out.println("│  5. Ver sala (cuadricula)         │");
        System.out.println("│  6. Gestionar asiento             │");
        System.out.println("│  7. Ver boletas vendidas          │");
        System.out.println("│  8. Resumen del dia               │");
        System.out.println("│  0. Salir                         │");
        System.out.println("└──────────────────────────────────┘");
    }

    // ── Opcion 1: Cartelera ───────────────────────────────────────────────────
    static void verCartelera() {
        System.out.println("═════════════════ CARTELERA ═════════════════");
        Pelicula[] peli = taquilla.getPeliculas();
        for (int i = 0; i < taquilla.getNumPeliculas(); i++) {
            System.out.println("  [" + i + "] " + peli[i]);
        }
    }

    // ── Opcion 2: Buscar pelicula (uso de String.contains) ────────────────────
    static void buscarPelicula() {
        System.out.print("Ingrese titulo o parte del titulo: ");
        String texto = sc.nextLine().trim();
        taquilla.buscarPelicula(texto);
    }

    // ── Opcion 3: Funciones ───────────────────────────────────────────────────
    static void verFunciones() {
        System.out.println("═════════════════ FUNCIONES HOY ═════════════════");
        Funcion[] func = taquilla.getFunciones();
        for (int i = 0; i < taquilla.getNumFunciones(); i++) {
            System.out.println("  " + func[i]);
        }
    }

    // ── Opcion 4: Comprar boleta ──────────────────────────────────────────────
    static void comprarBoleta() {
        System.out.println("════════════ COMPRA DE BOLETA ════════════");

        // Datos del cliente
        System.out.print("Nombre    : "); String nombre = sc.nextLine().trim();
        System.out.print("Cedula    : "); String cedula = sc.nextLine().trim();
        System.out.print("Estudiante (s/n): ");
        boolean est = sc.nextLine().trim().equalsIgnoreCase("s");
        Cliente cliente = new Cliente(nombre, cedula, est);

        // Funcion
        verFunciones();
        int idFuncion = leerInt("ID de funcion: ");
        Funcion funcion = taquilla.getFuncionPorId(idFuncion);
        if (funcion == null) { System.out.println("  Funcion no encontrada."); return; }

        // Tipo de boleta
        System.out.println("  1-General  2-Preferencial+Combo  3-VIP  4-VIP+Cena");
        int tipo = leerInt("Tipo: ");

        // Asiento (cuadricula)
        taquilla.dibujarSala();
        System.out.println("  Fila: A=0 B=1 C=2 D=3 E=4 F=5");
        int fila = leerInt("Fila (0-5): ");
        int col  = leerInt("Columna (0-9): ");

        // Redimir puntos
        double descuento = 0;
        if (cliente.puedeRedimirPuntos()) {
            System.out.println("  ★ Puede canjear 10 puntos por $5.000 de descuento.");
            System.out.print("  ¿Canjear? (s/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("s"))
                descuento = cliente.redimirPuntos();
        }

        Boleta boleta = taquilla.venderBoleta(tipo, fila, col, funcion, cliente);
        if (boleta != null) {
            // Factura bonita con String.format
            double total = boleta.calcularPrecio() - descuento;
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║                FACTURA CINEX                 ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.printf( "║  %-18s %-26s║%n", "Cliente:", cliente.getNombre());
            System.out.printf( "║  %-18s %-26s║%n", "Pelicula:", funcion.getPelicula().getTitulo());
            System.out.printf( "║  %-18s %-26s║%n", "Tipo boleta:", boleta.getTipo());
            System.out.printf( "║  %-18s %-26s║%n", "Asiento:", boleta.getAsiento());
            System.out.println("║──────────────────────────────────────────────║");
            System.out.printf( "║  %-18s $%-25,.0f║%n", "Precio base:", boleta.calcularPrecio());
            if (est)       System.out.printf("║  %-18s %-26s║%n", "Descuento:", "15% estudiante");
            if (descuento > 0) System.out.printf("║  %-18s -$%-24,.0f║%n", "Puntos canjeados:", descuento);
            System.out.println("║══════════════════════════════════════════════║");
            System.out.printf( "║  %-18s $%-25,.0f║%n", "TOTAL:", total);
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.printf("  Puntos acumulados: %d%n", cliente.getPuntos());
        }
    }

    // ── Opcion 6: Gestionar asiento ───────────────────────────────────────────
    static void gestionarAsiento() {
        taquilla.dibujarSala();
        System.out.println("  Opciones: 1-Ocupar  2-Liberar  3-Reservar");
        int accion = leerInt("Accion: ");
        System.out.println("  Fila: A=0 B=1 C=2 D=3 E=4 F=5");
        int fila = leerInt("Fila (0-5): ");
        int col  = leerInt("Columna (0-9): ");
        Asiento a = taquilla.getAsiento(fila, col);
        if (a == null) { System.out.println("  Posicion invalida."); return; }
        switch (accion) {
            case 1 -> { if (a.ocupar())   System.out.println("  Asiento " + a.codigo() + " ocupado.");
                        else System.out.println("  No disponible."); }
            case 2 -> { a.liberar(); System.out.println("  Asiento " + a.codigo() + " liberado."); }
            case 3 -> { if (a.reservar()) System.out.println("  Asiento " + a.codigo() + " reservado.");
                        else System.out.println("  No disponible."); }
            default -> System.out.println("  Accion no valida.");
        }
        taquilla.dibujarSala();
    }

    // ── Utilitarios ───────────────────────────────────────────────────────────
    static int leerInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) { sc.next(); System.out.print(msg); }
        int v = sc.nextInt(); sc.nextLine(); return v;
    }
}
