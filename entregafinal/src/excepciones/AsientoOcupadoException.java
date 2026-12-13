package excepciones;

/** Se lanza al intentar ocupar un asiento que ya no esta libre. */
public class AsientoOcupadoException extends Exception {
    private String codigoAsiento;

    public AsientoOcupadoException(String codigoAsiento) {
        super("El asiento " + codigoAsiento + " no esta disponible.");
        this.codigoAsiento = codigoAsiento;
    }

    public String getCodigoAsiento() { return codigoAsiento; }
}
