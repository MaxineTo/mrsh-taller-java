package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas.service.impl.NumeroCuentaServiceImpl;

@SpringBootTest
public class NumeroCuentaServiceContextTest {

    private final NumeroCuentaService numeroCuentaService;

    @Autowired
    public NumeroCuentaServiceContextTest(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Test
    void beanExisteYEsLaImplementacionEsperada() {
        assertNotNull(numeroCuentaService);
        assertTrue(numeroCuentaService instanceof NumeroCuentaServiceImpl);
    }

    @Test
    void beanGeneraUnNumeroDeDiezDigitos() {
        String numero = numeroCuentaService.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }
}