package mx.taller.cuentas.model;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;

public class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void preparar() {
        cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("Ciclo 1: Guarda el numero y nace sin ID.")
    public void crearCreada(){
        assertEquals("1000000000", cuenta.getNumero());
        assertNull(cuenta.getId());
    }

    @Test
    @DisplayName ("Ciclo 8 R3: Saldo insuficiente.")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(
            SaldoInsuficienteException.class,
            () -> cuenta.cargar(new BigDecimal("100.01")));

            assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 2: Monto nulo o en blanco es inválido.")
    void montoNuloOEnBlancoEsInvalido() {
        assertAll(
            () -> assertThrows(DatoInvalidoException.class,
                () -> new Cuenta("1000000000", null, new BigDecimal("100.00"))),
            () -> assertThrows(DatoInvalidoException.class,
                () -> new Cuenta("1000000000", "  ", new BigDecimal("100.00")))); 
    }

    @Test
    @DisplayName("Ciclo 3: Saldo inicial negativo es inválido.")
    void saldoInicialNegativoLanzaMontoInvalidoException() {
        assertThrows(MontoInvalidoException.class,
            () -> new Cuenta("1000000000", "Ana López", new BigDecimal("-0.01")));
    }

    @Test
    @DisplayName("Ciclo 4: Abonar 50.00 aumenta el saldo a 150.00.")
    void abonarAumentaSaldo() {
        cuenta.abonar(new BigDecimal("50.00"));
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("150.00")));
    }

    @Test
    @DisplayName("Ciclo 5: Abonar cero o negativo es inválido y no cambia el saldo.")
    void abonarMontoNoPositivoEsInvalido() {
        assertAll(
            () -> {
                assertThrows(MontoInvalidoException.class,
                    () -> cuenta.abonar(BigDecimal.ZERO));
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(MontoInvalidoException.class,
                    () -> cuenta.abonar(new BigDecimal("-0.01")));
                assertSaldo("100.00");
            }
        );
    }

    // No rojo en test porque la lógica de negocio ya está implementada en la clase `Cuenta`. 
    // Solo se necesita un test que verifique que la lógica funciona como se espera.
    @Test
    @DisplayName("Ciclo 6: Cargar 30.00 deja el saldo en 70.00.")
    void cargarDisminuyeSaldo() {
        cuenta.cargar(new BigDecimal("30.00"));

        assertSaldo("70.00");
    }

    @Test
    @DisplayName("Ciclo 7: Cargar cero o negativo es inválido y no cambia el saldo.")
    void cargarMontoNoPositivoEsInvalido() {
        assertAll(
            () -> {
                assertThrows(MontoInvalidoException.class,
                    () -> cuenta.cargar(BigDecimal.ZERO));
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(MontoInvalidoException.class,
                    () -> cuenta.cargar(new BigDecimal("-0.01")));
                assertSaldo("100.00");
            }
        );
    }

    private void assertSaldo(String saldoEsperado) {
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal(saldoEsperado)));
    }

}
