package mx.taller.cuentas.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.exception.CuentaBloqueadaException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.util.MontoUtil;

@Entity
@Table(name = "cuentas")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;
    private String titular;

    @Column(precision = 15, scale = 2)
    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
    private EstatusCuenta estatus;

    /** Ciclos 1-3: crea la cuenta, valida el titular y valida el saldo inicial. */
    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        validarTitular(titular);
        if (saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.estatus = EstatusCuenta.ACTIVA;
    }

    /** Ciclo 1: permite asignar el id cuando la capa de persistencia guarda la cuenta. */
    public void setId(Long id) {
        this.id = id;
    }

    /** Ciclos 4 y 5: suma montos positivos y rechaza montos cero o negativos; ciclo 12 verifica que una cuenta bloqueada no abone. */
    public void abonar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        validarActiva();
        saldo = saldo.add(monto);
    }

    /** Ciclos 6, 7 y 8: resta montos válidos, rechaza montos inválidos y detecta saldo insuficiente; ciclo 13 verifica cuentas bloqueadas. */
    public void cargar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        validarActiva();
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente para cargar " + monto);
        }
        saldo = saldo.subtract(monto);
    }

    /** Ciclo 10: cambia el estatus de la cuenta a BLOQUEADA. */
    public void bloquear() {
        estatus = EstatusCuenta.BLOQUEADA;
    }

    /** Ciclo 11: cambia el estatus de la cuenta a ACTIVA. */
    public void desbloquear() {
        estatus = EstatusCuenta.ACTIVA;
    }

    /** Ciclos 12 y 13: impide abonar o cargar cuando la cuenta está bloqueada. */
    private void validarActiva() {
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta " + numero + " está bloqueada");
        }
    }

    /** Ciclos 2 y 15: valida una sola vez que el titular no sea nulo ni esté vacío; lo usan el constructor y actualizarTitular. */
    private static void validarTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
    }

    /** Ciclos 14 y 15: cambia el titular solo después de validar que no sea nulo ni esté vacío. */
    public void actualizarTitular(String titular) {
        validarTitular(titular);
        this.titular = titular;
    }
}
