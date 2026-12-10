package mx.taller.cuentas.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import mx.taller.cuentas.service.NumeroCuentaService;

// The @Slf4j annotation is a Lombok annotation that provides a logger instance for the class. It allows you to log messages without having to manually create a logger instance.
@Slf4j
@Component
public class InicioRunner implements CommandLineRunner {

    private final NumeroCuentaService numeroCuentaService;

    public InicioRunner(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Override
    public void run(String... args) {
        log.info("cuentas-api iniciada");
        log.info("Número de cuenta de ejemplo: {}", numeroCuentaService.siguiente());
    }
}
