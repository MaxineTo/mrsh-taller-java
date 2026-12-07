package mx.taller.cuentas.util;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;

class MontoUtilTest {

    @Test
    void montoPositivoEsValido() {
        assertDoesNotThrow(() -> MontoUtil.validarPositivo(new BigDecimal("1.00")));
    }

    @Test
    void ceroNegativoYNuloLanzanMontoInvalidoException() {
        assertAll(
            () -> assertThrows(MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(BigDecimal.ZERO)),
            () -> assertThrows(MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(new BigDecimal("-0.01"))),
            () -> assertThrows(MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(null))
        );
    }

    @Test
    void montoInvalidoExceptionEsDatoInvalidoException() {
        assertThrows(DatoInvalidoException.class,
            () -> MontoUtil.validarPositivo(BigDecimal.ZERO));
    }
}