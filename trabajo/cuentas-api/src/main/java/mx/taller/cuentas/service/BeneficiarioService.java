package mx.taller.cuentas.service;

import mx.taller.cuentas.model.Beneficiario;

public interface BeneficiarioService {

    Beneficiario crear(String alias, String numeroCuentaDestino);

    Beneficiario buscarPorId(Long id);
}