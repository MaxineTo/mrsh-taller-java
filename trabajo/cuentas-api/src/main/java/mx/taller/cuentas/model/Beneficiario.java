package mx.taller.cuentas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Beneficiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String alias;
    private String numeroCuentaDestino;
    private boolean activo;

    protected Beneficiario() {
    }

    public Beneficiario(String alias, String numeroCuentaDestino) {
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.activo = true;
    }

    public void actualizar(String alias, String numeroCuentaDestino, boolean activo) {
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public String getAlias() {
        return alias;
    }

    public String getNumeroCuentaDestino() {
        return numeroCuentaDestino;
    }

    public boolean isActivo() {
        return activo;
    }
}