package mx.taller.cuentas.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BeneficiarioTest {

    private Beneficiario beneficiario;

    @BeforeEach
    void preparar() {
        beneficiario = new Beneficiario("Mamá", "1234567890");
    }

    @Test
    @DisplayName("Un beneficiario nuevo guarda alias y cuenta destino, sin id")
    void crearBeneficiario() {
        assertAll(
                () -> assertEquals("Mamá", beneficiario.getAlias()),
                () -> assertEquals("1234567890", beneficiario.getNumeroCuentaDestino()),
                () -> assertNull(beneficiario.getId()));
    }

    @Test
    @DisplayName("Un beneficiario nuevo nace activo")
    void beneficiarioNuevoNaceActivo() {
        assertTrue(beneficiario.isActivo());
    }
}