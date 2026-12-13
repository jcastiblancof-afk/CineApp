package modelo;

public class BoletaPreferencial extends Boleta {
    private static final double PRECIO_BASE   = 18000;
    private static final double RECARGO_COMBO = 3000;
    private boolean incluyeCombo;

    public BoletaPreferencial(int numero, String asiento,
                               Funcion funcion, Cliente cliente, boolean incluyeCombo) {
        super(numero, asiento, funcion, cliente);
        this.incluyeCombo = incluyeCombo;
    }

    @Override
    public double calcularPrecio() {
        double p = PRECIO_BASE + (incluyeCombo ? RECARGO_COMBO : 0);
        return cliente.isEstudiante() ? p * 0.85 : p;
    }

    @Override
    public String getTipo() { return incluyeCombo ? "PREF+COMBO" : "PREFERENCIAL"; }

    public boolean isIncluyeCombo() { return incluyeCombo; }
}
