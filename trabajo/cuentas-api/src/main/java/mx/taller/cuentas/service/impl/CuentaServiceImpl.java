package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.CuentaConSaldoException;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.CuentaService;
import mx.taller.cuentas.service.NumeroCuentaService;

/**
 * Material base del módulo 6: esqueleto. Cada método se construye con una
 * prueba primero; las dependencias y el constructor llegan con la primera.
 */
@Service
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;
    private final NumeroCuentaService numeroCuentaService;

    /** P1: crea el servicio con las interfaces necesarias para generar números y guardar cuentas. */
    public CuentaServiceImpl(CuentaRepository cuentaRepository,
            NumeroCuentaService numeroCuentaService) {
        this.cuentaRepository = cuentaRepository;
        this.numeroCuentaService = numeroCuentaService;
    }

    /** P1: prueba que abre una cuenta generando su número y guardándola. */
    @Override
    public Cuenta abrir(String titular, BigDecimal saldoInicial) {
        String numero = numeroCuentaService.siguiente();
        Cuenta cuenta = new Cuenta(numero, titular, saldoInicial);
        return cuentaRepository.save(cuenta);
    }

    /** P2 y P3: prueba que consulta una cuenta existente y rechaza una inexistente con R5. */
    @Override
    public Cuenta consultar(Long id) {
        return cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNoEncontradaException(id));
    }

    /** P4: prueba que devuelve todas las cuentas proporcionadas por el repositorio. */
    @Override
    public List<Cuenta> listar() {
        throw new UnsupportedOperationException("Pendiente: listar");
    }

    /** P5 y P6: prueba el rechazo de cuentas inexistentes y la actualización y guardado del titular. */
    @Override
    public Cuenta actualizarTitular(Long id, String titular) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNoEncontradaException(id));
        cuenta.actualizarTitular(titular);
        return cuentaRepository.save(cuenta);
    }

    /** P7-P10: prueba cuentas inexistentes, cierres con saldo cero o positivo y fallos del repositorio. */
    @Override
    public void cerrar(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNoEncontradaException(id));
        if (cuenta.getSaldo().compareTo(BigDecimal.ZERO) == 0) {
            cuentaRepository.deleteById(id);
            return;
        }
        throw new CuentaConSaldoException("No se puede cerrar una cuenta con saldo mayor que cero");
    }
}
