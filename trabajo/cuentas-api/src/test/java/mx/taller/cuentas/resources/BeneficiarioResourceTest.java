package mx.taller.cuentas.resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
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
}