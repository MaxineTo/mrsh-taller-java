package mx.taller.cuentas.service.impl;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.repository.BeneficiarioRepository;
import mx.taller.cuentas.service.BeneficiarioService;

@Service
public class BeneficiarioServiceImpl implements BeneficiarioService {

    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioServiceImpl(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    @Override
    public Beneficiario crear(String alias, String numeroCuentaDestino) {
        Beneficiario beneficiario = new Beneficiario(alias, numeroCuentaDestino);
        return beneficiarioRepository.save(beneficiario);
    }
}