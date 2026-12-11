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
import mx.taller.cuentas.dto.BeneficiarioRequestDto;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.service.BeneficiarioService;

@Component
@Path("/beneficiarios")
@Produces(MediaType.APPLICATION_JSON)
public class BeneficiarioResource {

    private final BeneficiarioService beneficiarioService;

    public BeneficiarioResource(BeneficiarioService beneficiarioService) {
        this.beneficiarioService = beneficiarioService;
    }

    @GET
    public Response listar() {
        List<Beneficiario> beneficiarios = beneficiarioService.listar();
        return Response.ok(beneficiarios).build();
    }

    @GET
    @Path("/{id}")
    public Response consultar(@PathParam("id") Long id) {
        Beneficiario beneficiario = beneficiarioService.buscarPorId(id);
        return Response.ok(beneficiario).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response crear(BeneficiarioRequestDto request) {
        Beneficiario beneficiario = beneficiarioService.crear(
                request.getAlias(), request.getNumeroCuentaDestino());
        URI location = URI.create("/beneficiarios/" + beneficiario.getId());
        return Response.created(location).entity(beneficiario).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response actualizar(@PathParam("id") Long id, BeneficiarioRequestDto request) {
        Beneficiario beneficiario = beneficiarioService.actualizar(id, request.getAlias(),
                request.getNumeroCuentaDestino(), request.isActivo());
        return Response.ok(beneficiario).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        beneficiarioService.eliminar(id);
        return Response.noContent().build();
    }
}