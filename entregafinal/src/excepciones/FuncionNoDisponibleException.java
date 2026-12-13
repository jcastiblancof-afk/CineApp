package excepciones;

/** Se lanza al intentar comprar una boleta para una funcion inactiva o sin lugares. */
public class FuncionNoDisponibleException extends Exception {
    public FuncionNoDisponibleException(String motivo) {
        super("Funcion no disponible: " + motivo);
    }
}
