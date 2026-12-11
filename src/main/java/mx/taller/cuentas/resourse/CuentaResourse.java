
package mx.taller.cuentas.resourse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.DELETE;
import java.net.URI;
import java.util.List;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;
import org.springframework.stereotype.Component;

@Component
@Path("/cuentasABC")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class CuentaResourse {
    private final CuentaService cuentaService;

    public CuentaResourse(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }
    @GET
    public List<Cuenta> listar() {
        return cuentaService.listar();
    }
    @GET
    @Path("/{id}")
    public Cuenta consultar(@PathParam("id") Long id) {
        return cuentaService.consultar(id); 
    }

    @POST
    public Response abrir(CuentaRequestDto dto) {
        Cuenta cuenta = cuentaService.abrir(dto.getTitular(), dto.getSaldoInicial());
        URI location = UriBuilder.fromPath("/cuentas/{id}").build(cuenta.getId());
        return Response.created(location).entity(cuenta).build();
    }

    @PUT
    @Path("/{id}/titular")
    public Response actualizarTitular(@PathParam("id") Long id, CuentaRequestDto dto) {
        return Response.ok(cuentaService.actualizarTitular(id, dto.getTitular())).build();
    }
    
    @DELETE
    @Path("/{id}")
    public Response cerrar(@PathParam("id") Long id) {
        cuentaService.cerrar(id);
        return Response.noContent().build();
    }
}
