package mx.taller.cuentas.mapper;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.RecursoNoEncontradoException;

@Provider
public class RecursoNoEncontradoExceptionMapper implements ExceptionMapper<RecursoNoEncontradoException> {
    @Override
    public Response toResponse(RecursoNoEncontradoException exception) {
        ErrorDto error = new ErrorDto("NO_ENCONTRADO", exception.getMessage());
        //error.setMessage(exception.getMessage());

        return Response.status(Response.Status.NOT_FOUND).entity(error).build();
    }
}
