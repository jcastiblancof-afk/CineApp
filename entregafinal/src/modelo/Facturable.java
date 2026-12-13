package modelo;

/**
 * Interfaz Facturable — implementada por Boleta y Reserva.
 * Obliga a ambas clases a generar un resumen de factura y un total.
 */
public interface Facturable {
    /** Retorna el monto total a cobrar. */
    double calcularTotal();

    /** Retorna un texto de una linea con el resumen de la factura. */
    String generarResumen();
}
