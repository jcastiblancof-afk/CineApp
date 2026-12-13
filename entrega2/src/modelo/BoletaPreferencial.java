package modelo;

/**
 * BoletaPreferencial — precio base $18.000.
 * Incluye palomitas (recargo de $3.000).
 * Descuento del 15% si el cliente es estudiante.
 */
public class BoletaPreferencial extends Boleta {
    private static final double PRECIO_BASE    = 18000;
    private static final double RECARGO_COMBO  = 3000;

    private boolean incluyeCombo;

    public BoletaPreferencial(int numero, String asiento,
                               Funcion funcion, Cliente cliente, boolean incluyeCombo) {
        super(numero, asiento, funcion, cliente);
        this.incluyeCombo = incluyeCombo;
    }

    @Override
    public double calcularPrecio() {
        double precio = PRECIO_BASE;
        if (incluyeCombo) precio += RECARGO_COMBO;
        if (cliente.isEstudiante()) precio *= 0.85;
        return precio;
    }

    @Override
    public String getTipo() {
        return incluyeCombo ? "PREF+COMBO" : "PREFERENCIAL";
    }

    public boolean isIncluyeCombo() { return incluyeCombo; }
}
