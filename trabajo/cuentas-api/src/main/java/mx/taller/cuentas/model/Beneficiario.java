package mx.taller.cuentas.model;

public class Beneficiario {

    private Long id;
    private String alias;
    private String numeroCuentaDestino;
    private boolean activo;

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