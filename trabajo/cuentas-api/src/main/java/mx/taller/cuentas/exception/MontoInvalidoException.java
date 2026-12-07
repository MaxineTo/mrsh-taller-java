package mx.taller.cuentas.exception;

public class MontoInvalidoException extends DatoInvalidoException {
    // Ciclo 5: Monto inválido es una excepción de negocio.
    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

