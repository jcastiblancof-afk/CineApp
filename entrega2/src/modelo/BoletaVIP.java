package modelo;

/**
 * BoletaVIP — precio base $25.000.
 * Incluye cena ($15.000 adicionales) y zona VIP.
 * NO aplica descuento estudiantil (servicio premium).
 */
public class BoletaVIP extends Boleta {
    private static final double PRECIO_BASE  = 25000;
    private static final double PRECIO_CENA  = 15000;

    private boolean incluyeCena;

    public BoletaVIP(int numero, String asiento,
                     Funcion funcion, Cliente cliente, boolean incluyeCena) {
        super(numero, asiento, funcion, cliente);
        this.incluyeCena = incluyeCena;
    }

    @Override
    public double calcularPrecio() {
        // VIP no aplica descuento estudiantil
        return incluyeCena ? PRECIO_BASE + PRECIO_CENA : PRECIO_BASE;
    }

    @Override
    public String getTipo() {
        return incluyeCena ? "VIP+CENA" : "VIP";
    }

    public boolean isIncluyeCena() { return incluyeCena; }
}
