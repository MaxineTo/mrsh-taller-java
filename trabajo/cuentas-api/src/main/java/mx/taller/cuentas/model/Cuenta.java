package mx.taller.cuentas.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;

public class Cuenta {
    
    @Getter
    private Long id;
    private String numero;
    @Getter
    private String titular;
    private BigDecimal saldo;

    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
        if (saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }

        this.id = null;
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void cargar(BigDecimal monto) {
        // Ciclo 7
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new MontoInvalidoException("El monto a cargar debe ser mayor que cero");
        }
        if (monto.compareTo(saldo) > 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo = saldo.subtract(monto);
    }
    public void abonar(BigDecimal monto) {
        
        // Ciclo 5
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new MontoInvalidoException("El monto a abonar debe ser mayor que cero");
        }
        saldo = saldo.add(monto);
    }

    String getNumero() {
        return numero;
    }

    BigDecimal getSaldo() {
        return saldo;
    }

}
