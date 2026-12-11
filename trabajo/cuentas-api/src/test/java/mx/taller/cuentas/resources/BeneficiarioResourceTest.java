package mx.taller.cuentas.resources;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.BeneficiarioRequestDto;
import mx.taller.cuentas.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.resource.BeneficiarioResource;
import mx.taller.cuentas.service.BeneficiarioService;

@ExtendWith(MockitoExtension.class)
class BeneficiarioResourceTest {

    @Mock
    private BeneficiarioService beneficiarioService;

    @InjectMocks
    private BeneficiarioResource beneficiarioResource;

    @Test
    void listarResponde200ConLosBeneficiarios() {
        List<Beneficiario> beneficiarios = List.of(
                new Beneficiario("Mamá", "1234567890"),
                new Beneficiario("Trabajo", "0987654321"));
        when(beneficiarioService.listar()).thenReturn(beneficiarios);

        Response response = beneficiarioResource.listar();

        assertEquals(200, response.getStatus());
        assertSame(beneficiarios, response.getEntity());
        verify(beneficiarioService).listar();
    }

    @Test
    void consultarResponde200ConElBeneficiario() {
        Beneficiario beneficiario = new Beneficiario("Mamá", "1234567890");
        when(beneficiarioService.buscarPorId(7L)).thenReturn(beneficiario);

        Response response = beneficiarioResource.consultar(7L);

        assertEquals(200, response.getStatus());
        assertSame(beneficiario, response.getEntity());
        verify(beneficiarioService).buscarPorId(7L);
    }

    @Test
    void consultarPropagaExcepcionCuandoNoExiste() {
        BeneficiarioNoEncontradoException exception = new BeneficiarioNoEncontradoException(99L);
        when(beneficiarioService.buscarPorId(99L)).thenThrow(exception);

        BeneficiarioNoEncontradoException resultado = assertThrows(
                BeneficiarioNoEncontradoException.class,
                () -> beneficiarioResource.consultar(99L));

        assertSame(exception, resultado);
        verify(beneficiarioService).buscarPorId(99L);
    }

    @Test
    void crearResponde201ConLocation() {
        BeneficiarioRequestDto request = new BeneficiarioRequestDto();
        request.setAlias("Mamá");
        request.setNumeroCuentaDestino("1234567890");
        Beneficiario beneficiario = mock(Beneficiario.class);
        when(beneficiario.getId()).thenReturn(21L);
        when(beneficiarioService.crear("Mamá", "1234567890")).thenReturn(beneficiario);

        Response response = beneficiarioResource.crear(request);

        assertEquals(201, response.getStatus());
        assertEquals("/beneficiarios/21", response.getLocation().getPath());
        assertSame(beneficiario, response.getEntity());
        verify(beneficiarioService).crear("Mamá", "1234567890");
    }

    @Test
    void actualizarResponde200ConElBeneficiarioActualizado() {
        BeneficiarioRequestDto request = new BeneficiarioRequestDto();
        request.setAlias("Trabajo");
        request.setNumeroCuentaDestino("0987654321");
        request.setActivo(false);
        Beneficiario actualizado = new Beneficiario("Trabajo", "0987654321");
        when(beneficiarioService.actualizar(7L, "Trabajo", "0987654321", false)).thenReturn(actualizado);

        Response response = beneficiarioResource.actualizar(7L, request);

        assertEquals(200, response.getStatus());
        assertSame(actualizado, response.getEntity());
        verify(beneficiarioService).actualizar(7L, "Trabajo", "0987654321", false);
    }

    @Test
    void eliminarResponde204() {
        Response response = beneficiarioResource.eliminar(7L);

        assertEquals(204, response.getStatus());
        verify(beneficiarioService).eliminar(7L);
    }
}