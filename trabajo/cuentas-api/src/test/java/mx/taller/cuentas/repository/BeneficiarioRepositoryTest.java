package mx.taller.cuentas.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.model.Beneficiario;

@DataJpaTest
class BeneficiarioRepositoryTest {

    private final BeneficiarioRepository beneficiarioRepository;
    private final TestEntityManager entityManager;

    @Autowired
    BeneficiarioRepositoryTest(BeneficiarioRepository beneficiarioRepository,
            TestEntityManager entityManager) {
        this.beneficiarioRepository = beneficiarioRepository;
        this.entityManager = entityManager;
    }

    @Test
    void buscarPorAliasEncuentraBeneficiarioPersistido() {
        beneficiarioRepository.save(new Beneficiario("Mamá", "1234567890"));
        entityManager.flush();
        entityManager.clear();

        Optional<Beneficiario> resultado = beneficiarioRepository.findByAlias("Mamá");

        assertTrue(resultado.isPresent());
        assertEquals("1234567890", resultado.orElseThrow().getNumeroCuentaDestino());
    }
}