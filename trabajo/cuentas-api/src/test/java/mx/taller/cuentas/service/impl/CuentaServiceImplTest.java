package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.CuentaConSaldoException;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;

/**
 * Material base del módulo 6: esqueleto vacío. Aquí van las anotaciones de
 * Mockito, los dobles de prueba y cada prueba, una a la vez y antes de su código.
 */
@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    @DisplayName("P1: abrir pide el número, crea y guarda la cuenta")
    void abrirCreaYGuardaLaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocation -> {
            Cuenta cuenta = invocation.getArgument(0);
            cuenta.setId(1L);
            return cuenta;
        });

        Cuenta resultado = cuentaService.abrir("Ana López", new BigDecimal("100.00"));

        assertAll(
                () -> assertEquals(1L, resultado.getId()),
                () -> assertEquals("1000000000", resultado.getNumero()),
                () -> assertEquals("Ana López", resultado.getTitular()));
        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P2: consultar devuelve la cuenta encontrada")
    void consultarDevuelveLaCuentaEncontrada() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta resultado = cuentaService.consultar(1L);

        assertSame(cuenta, resultado);
    }

    @Test
    @DisplayName("P3 (R5): consultar una cuenta inexistente lanza CuentaNoEncontradaException")
    void consultarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.consultar(99L));
    }

    @Test
    @DisplayName("P4: listar devuelve las cuentas del repositorio")
    void listarDevuelveLasCuentasDelRepositorio() {
        List<Cuenta> cuentas = List.of(
                new Cuenta("1000000000", "Ana López", BigDecimal.ZERO),
                new Cuenta("1000000001", "Luis Pérez", BigDecimal.ZERO));
        when(cuentaRepository.findAll()).thenReturn(cuentas);

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
    }

    @Test
    @DisplayName("P5 (R5): actualizarTitular rechaza una cuenta inexistente")
    void actualizarTitularCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.actualizarTitular(99L, "Ana María López"));
        verify(cuentaRepository, never()).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P6: actualizarTitular cambia el titular y guarda la cuenta")
    void actualizarTitularCuentaExistenteCambiaYGuarda() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepository.save(cuenta)).thenReturn(cuenta);

        Cuenta resultado = cuentaService.actualizarTitular(1L, "Ana María López");

        assertEquals("Ana María López", resultado.getTitular());
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7 (R5): cerrar rechaza una cuenta inexistente")
    void cerrarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.cerrar(99L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P8: cerrar borra una cuenta con saldo cero")
    void cerrarCuentaConSaldoCeroLaBorra() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        cuentaService.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("P9 (R6): cerrar rechaza una cuenta con saldo positivo")
    void cerrarCuentaConSaldoPositivoLanzaExcepcion() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        assertThrows(CuentaConSaldoException.class,
                () -> cuentaService.cerrar(1L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P10: cerrar propaga el error del repositorio al borrar")
    void cerrarPropagaErrorDelRepositorio() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        doThrow(new IllegalStateException("Fallo al borrar"))
                .when(cuentaRepository).deleteById(1L);

        assertThrows(IllegalStateException.class, () -> cuentaService.cerrar(1L));
    }
}
