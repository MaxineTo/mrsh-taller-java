package mx.taller.cuentas.service.impl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.RecursoNoEncontradoException;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.repository.BeneficiarioRepository;

@ExtendWith(MockitoExtension.class)
class BeneficiarioServiceImplTest {

    @Mock
    private BeneficiarioRepository beneficiarioRepository;

    @InjectMocks
    private BeneficiarioServiceImpl beneficiarioService;

    @Test
    @DisplayName("Crear un beneficiario válido lo guarda y lo devuelve")
    void crearBeneficiarioValidoLoGuardaYLoDevuelve() {
        when(beneficiarioRepository.save(any(Beneficiario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Beneficiario resultado = beneficiarioService.crear("Mamá", "1234567890");

        assertAll(
                () -> assertEquals("Mamá", resultado.getAlias()),
                () -> assertEquals("1234567890", resultado.getNumeroCuentaDestino()),
                () -> assertTrue(resultado.isActivo()));
        verify(beneficiarioRepository).save(any(Beneficiario.class));
    }

    @Test
    @DisplayName("Crear un beneficiario rechaza un número de cuenta que no tiene diez dígitos")
    void crearBeneficiarioConNumeroDestinoInvalidoLanzaExcepcion() {
        assertThrows(DatoInvalidoException.class,
                () -> beneficiarioService.crear("Mamá", "123456789"));

        verify(beneficiarioRepository, never()).save(any(Beneficiario.class));
    }

    @Test
    @DisplayName("Buscar por id devuelve el beneficiario encontrado")
    void buscarPorIdDevuelveElBeneficiarioEncontrado() {
        Beneficiario esperado = new Beneficiario("Mamá", "1234567890");
        when(beneficiarioRepository.findById(7L)).thenReturn(Optional.of(esperado));

        Beneficiario resultado = beneficiarioService.buscarPorId(7L);

        assertSame(esperado, resultado);
    }

    @Test
    @DisplayName("Buscar por id inexistente lanza excepción de recurso no encontrado")
    void buscarPorIdInexistenteLanzaExcepcion() {
        when(beneficiarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class,
                () -> beneficiarioService.buscarPorId(99L));
    }

    @Test
    @DisplayName("Listar devuelve los beneficiarios del repositorio")
    void listarDevuelveLosBeneficiariosDelRepositorio() {
        List<Beneficiario> esperados = List.of(
                new Beneficiario("Mamá", "1234567890"),
                new Beneficiario("Trabajo", "0987654321"));
        when(beneficiarioRepository.findAll()).thenReturn(esperados);

        List<Beneficiario> resultado = beneficiarioService.listar();

        assertSame(esperados, resultado);
    }

    @Test
    @DisplayName("Actualizar modifica y guarda el beneficiario existente")
    void actualizarModificaYGuardaElBeneficiario() {
        Beneficiario existente = new Beneficiario("Mamá", "1234567890");
        when(beneficiarioRepository.findById(7L)).thenReturn(Optional.of(existente));
        when(beneficiarioRepository.save(existente)).thenReturn(existente);

        Beneficiario resultado = beneficiarioService.actualizar(7L, "Trabajo", "0987654321", false);

        assertAll(
                () -> assertSame(existente, resultado),
                () -> assertEquals("Trabajo", resultado.getAlias()),
                () -> assertEquals("0987654321", resultado.getNumeroCuentaDestino()),
                () -> assertEquals(false, resultado.isActivo()));
        verify(beneficiarioRepository).save(existente);
    }

    @Test
    @DisplayName("Actualizar rechaza un número de destino inválido sin cambiar el beneficiario")
    void actualizarConNumeroDestinoInvalidoLanzaExcepcion() {
        Beneficiario existente = new Beneficiario("Mamá", "1234567890");
        when(beneficiarioRepository.findById(7L)).thenReturn(Optional.of(existente));

        assertThrows(DatoInvalidoException.class,
                () -> beneficiarioService.actualizar(7L, "Trabajo", "123456789", false));

        verify(beneficiarioRepository, never()).save(any(Beneficiario.class));
        assertAll(
                () -> assertEquals("Mamá", existente.getAlias()),
                () -> assertEquals("1234567890", existente.getNumeroCuentaDestino()),
                () -> assertTrue(existente.isActivo()));
    }

    @Test
    @DisplayName("Eliminar borra el beneficiario existente")
    void eliminarBeneficiarioExistente() {
        Beneficiario existente = new Beneficiario("Mamá", "1234567890");
        when(beneficiarioRepository.findById(7L)).thenReturn(Optional.of(existente));

        beneficiarioService.eliminar(7L);

        verify(beneficiarioRepository).deleteById(7L);
    }
}