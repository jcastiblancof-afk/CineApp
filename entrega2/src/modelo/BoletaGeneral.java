package modelo;

/**
 * BoletaGeneral — precio base $14.000.
 * Descuento del 15% si el cliente es estudiante.
 */
public class BoletaGeneral extends Boleta {
    private static final double PRECIO_BASE = 14000;

    public BoletaGeneral(int numero, String asiento, Funcion funcion, Cliente cliente) {
        super(numero, asiento, funcion, cliente);
    }

    @Override
    public double calcularPrecio() {
        double precio = PRECIO_BASE;
        if (cliente.isEstudiante()) {
            precio *= 0.85;   // 15% descuento estudiante
        }
        return precio;
    }

    @Override
    public String getTipo() { return "GENERAL"; }
}
