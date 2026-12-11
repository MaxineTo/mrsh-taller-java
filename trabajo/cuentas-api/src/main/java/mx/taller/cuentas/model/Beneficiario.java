package mx.taller.cuentas.model;

public class Beneficiario {

    private Long id;
    private String alias;
    private String numeroCuentaDestino;

    public Beneficiario(String alias, String numeroCuentaDestino) {
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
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
}