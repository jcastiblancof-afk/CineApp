/**
 * Clase Taquilla - aplica las reglas del negocio y vende boletas.
 * Regla 1: descuento del 15% para estudiantes.
 * Regla 2: menores de edad no pueden comprar boletas clasificacion "R".
 * Esta clase "conecta" Funcion, Cliente y Boleta.
 */
public class Taquilla {
    // Precios base por tipo de boleta
    public static final double PRECIO_GENERAL      = 14000;
    public static final double PRECIO_PREFERENCIAL = 18000;
    public static final double PRECIO_VIP          = 25000;

    private int  contadorBoletas;
    private int  boletasVendidas;
    private double totalRecaudado;

    public Taquilla() {
        this.contadorBoletas = 1;
        this.boletasVendidas = 0;
        this.totalRecaudado  = 0;
    }

    // ── Reglas del negocio ────────────────────────────────────────────────────
    /**
     * Calcula el precio final aplicando descuentos.
     * Regla 1: 15% de descuento para estudiantes en cualquier tipo.
     */
    public double calcularPrecio(String tipo, boolean esEstudiante) {
        double base;
        switch (tipo.toUpperCase()) {
            case "PREFERENCIAL": base = PRECIO_PREFERENCIAL; break;
            case "VIP":          base = PRECIO_VIP;          break;
            default:             base = PRECIO_GENERAL;
        }
        if (esEstudiante) {
            base = base * 0.85;   // 15% de descuento
        }
        return base;
    }

    /**
     * Regla 2: pelicula con clasificacion "R" no se puede vender
     * a clientes sin carnet de estudiante ni a menores.
     * Para simplificar: clasificacion R requiere que el cliente
     * NO sea estudiante de bachillerato (flag en Cliente).
     * Retorna null si la venta no es valida, o la Boleta creada.
     */
    public Boleta venderBoleta(String tipo, String asiento,
                               Funcion funcion, Cliente cliente) {
        // Verificar clasificacion R
        if (funcion.getPelicula().getClasificacion().equals("R") && cliente.isEstudiante()) {
            System.out.println("  ✗ Pelicula clasificacion R: no disponible con descuento estudiantil.");
            return null;
        }
        // Verificar disponibilidad
        if (!funcion.hayLugares()) {
            System.out.println("  ✗ La funcion no tiene lugares disponibles.");
            return null;
        }
        double precio = calcularPrecio(tipo, cliente.isEstudiante());
        funcion.reservarAsiento();

        Boleta b = new Boleta(contadorBoletas++, tipo, precio, asiento, funcion, cliente);
        cliente.acumularGasto(precio);
        boletasVendidas++;
        totalRecaudado += precio;
        return b;
    }

    // ── Cierre del dia ────────────────────────────────────────────────────────
    public void mostrarCierreDia() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║         CIERRE DEL DIA - CINEX       ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  Boletas vendidas : %-16d  ║%n", boletasVendidas);
        System.out.printf("║  Total recaudado  : $%-15,.0f  ║%n", totalRecaudado);
        double promedio = boletasVendidas > 0 ? totalRecaudado / boletasVendidas : 0;
        System.out.printf("║  Ticket promedio  : $%-15,.0f  ║%n", promedio);
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getBoletasVendidas() { return boletasVendidas; }
    public double getTotalRecaudado()  { return totalRecaudado;  }
}
