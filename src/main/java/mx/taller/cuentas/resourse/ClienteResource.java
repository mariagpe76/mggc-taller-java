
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
import mx.taller.cuentas.dto.ClienteRequestDto;
import mx.taller.cuentas.model.Cliente;
import mx.taller.cuentas.service.ClienteService;
import org.springframework.stereotype.Component;

@Component
@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class ClienteResource {
    private final ClienteService clienteService;

    public ClienteResource(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    @GET
    public List<Cliente> listar() {
        return clienteService.listar();
    }
    @GET
    @Path("/{id}")
    public Response consultar(@PathParam("id") Long id) {
        Cliente cliente = clienteService.consultar(id);
        return Response.ok(cliente).build();
    }

    @POST
    public Response registrar(ClienteRequestDto dto) {
        Cliente cliente = clienteService.registrar(dto.getNombre(), dto.getCorreo());
        URI location = UriBuilder.fromPath("/clientes/{id}").build(cliente.getId());
        return Response.created(location).entity(cliente).build();
    }

    @PUT
    @Path("/{id}/nombre")
    public Response actualizarNombre(@PathParam("id") Long id, ClienteRequestDto dto) {
        return Response.ok(clienteService.actualizarNombre(id, dto.getNombre())).build();
    }

    @DELETE
    @Path("/{id}")
    public Response desactivar(@PathParam("id") Long id) {
        clienteService.desactivar(id);
        return Response.noContent().build();
    }
}

