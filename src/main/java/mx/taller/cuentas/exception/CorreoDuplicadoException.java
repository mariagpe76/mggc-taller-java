package mx.taller.cuentas.exception;

public class CorreoDuplicadoException extends ReglaNegocioException {

    public CorreoDuplicadoException(String correo) {
        super("Ya existe un cliente con el correo " + correo);
    }
}
