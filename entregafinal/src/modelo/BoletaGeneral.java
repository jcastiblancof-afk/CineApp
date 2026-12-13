package modelo;

public class BoletaGeneral extends Boleta {
    private static final double PRECIO_BASE = 14000;

    public BoletaGeneral(int numero, String asiento, Funcion funcion, Cliente cliente) {
        super(numero, asiento, funcion, cliente);
    }

    @Override
    public double calcularPrecio() {
        return cliente.isEstudiante() ? PRECIO_BASE * 0.85 : PRECIO_BASE;
    }

    @Override
    public String getTipo() { return "GENERAL"; }
}
