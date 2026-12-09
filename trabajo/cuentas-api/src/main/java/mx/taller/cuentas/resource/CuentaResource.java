package mx.taller.cuentas.resource;

import java.net.URI;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;

@Component
@Path("/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResource {

    private final CuentaService cuentaService;

    public CuentaResource(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GET
    public Response listar() {
        List<Cuenta> cuentas = cuentaService.listar();
        return Response.ok(cuentas).build();
    }

    @GET
    @Path("/{id}")
    public Response consultar(@PathParam("id") Long id) {
        Cuenta cuenta = cuentaService.consultar(id);
        return Response.ok(cuenta).build();
    }

    @POST
    public Response abrir(CuentaRequestDto request) {
        Cuenta cuenta = cuentaService.abrir(request.getTitular(), request.getSaldoInicial());
        URI location = URI.create("/cuentas/" + cuenta.getId());
        return Response.created(location).entity(cuenta).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizarTitular(@PathParam("id") Long id, CuentaRequestDto request) {
        Cuenta cuenta = cuentaService.actualizarTitular(id, request.getTitular());
        return Response.ok(cuenta).build();
    }

    @DELETE
    @Path("/{id}")
    public Response cerrar(@PathParam("id") Long id) {
        cuentaService.cerrar(id);
        return Response.noContent().build();
    }
}
