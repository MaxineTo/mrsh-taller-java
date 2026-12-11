package mx.taller.cuentas.resources;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.resource.CuentaResource;
import mx.taller.cuentas.service.CuentaService;

@ExtendWith(MockitoExtension.class)
public class CuentaResourceTest {
    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

    @Test
    @DisplayName("Consultar responde 200 con la cuenta que devuelve el servicio.")
    void consultarResponde200ConLaCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana Lopez", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaService.consultar(1L)).thenReturn(cuenta);

        Response response = cuentaResource.consultar(1L);

        assertEquals(200, response.getStatus());
        assertEquals(cuenta, response.getEntity());
    }
    @Test
    @DisplayName("Consultar una cuenta inexistente deja pasar la excepción")
    void consultarInexistenteConExcepcion() {
        when(cuentaService.consultar(1001L)).thenThrow(new CuentaNoEncontradaException(1001L));
        CuentaNoEncontradaException exception = assertThrows(CuentaNoEncontradaException.class,
            () -> cuentaResource.consultar(1001L));

        assertEquals("No existe la cuenta con id 1001", exception.getMessage());

    }

    @Test
    @DisplayName("Abrir una cuenta regresa 201 y la locacion es /cuentas/21")
    void abrirCuenta201() {
        // Arrange
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setTitular("Ramiro Juarez");
        dto.setSaldoInicial(BigDecimal.TEN);

        Cuenta cuenta = new Cuenta("1000000002", "Ramiro Juarez", BigDecimal.TEN);
        cuenta.setId(21L);
        when(cuentaService.abrir("Ramiro Juarez", BigDecimal.TEN)).thenReturn(cuenta);

        // Act
        Response response = cuentaResource.abrir(dto);

        // Assert
        assertEquals(201, response.getStatus());
        assertEquals("/cuentas/21", response.getLocation().getPath());
        verify(cuentaService).abrir(anyString(), any());
    }

    @Test
    @DisplayName("Cerrar cuenta verificada sin saldo")
    void cerrarCuenta() {
        // Arrange
        doNothing().when(cuentaService).cerrar(3L);

        // Act
        Response response = cuentaResource.cerrar(3L);

        // Assert
        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(3L);
    }
}
