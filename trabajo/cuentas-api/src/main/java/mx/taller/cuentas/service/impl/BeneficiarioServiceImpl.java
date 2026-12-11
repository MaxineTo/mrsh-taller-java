package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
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
        validarNumeroCuentaDestino(numeroCuentaDestino);
        Beneficiario beneficiario = new Beneficiario(alias, numeroCuentaDestino);
        return beneficiarioRepository.save(beneficiario);
    }

    private static void validarNumeroCuentaDestino(String numeroCuentaDestino) {
        if (numeroCuentaDestino == null || !numeroCuentaDestino.matches("\\d{10}")) {
            throw new DatoInvalidoException("El número de cuenta destino debe tener exactamente 10 dígitos");
        }
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        return beneficiarioRepository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));
    }

    @Override
    public List<Beneficiario> listar() {
        return beneficiarioRepository.findAll();
    }

    @Override
    public Beneficiario actualizar(Long id, String alias, String numeroCuentaDestino, boolean activo) {
        Beneficiario beneficiario = buscarPorId(id);
        validarNumeroCuentaDestino(numeroCuentaDestino);
        beneficiario.actualizar(alias, numeroCuentaDestino, activo);
        return beneficiarioRepository.save(beneficiario);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        beneficiarioRepository.deleteById(id);
    }
}