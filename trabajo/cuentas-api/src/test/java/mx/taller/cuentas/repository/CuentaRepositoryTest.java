package mx.taller.cuentas.repository;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.model.Cuenta;

@DataJpaTest
public class CuentaRepositoryTest {

	private final CuentaRepository cuentaRepository;
	private final TestEntityManager entityManager;

	@Autowired
        @SuppressWarnings("unused")
	CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
		this.cuentaRepository = cuentaRepository;
		this.entityManager = entityManager;
	}

	@Test
	void guardarAsignaId() {
		Cuenta cuentaGuardada = cuentaRepository.save(nuevaCuenta());

		assertNotNull(cuentaGuardada.getId());
	}

	@Test
	void buscarPorIdLeeLosDatosDeLaBase() {
		Cuenta cuentaGuardada = cuentaRepository.save(nuevaCuenta());
		entityManager.flush();
		entityManager.clear();

		Optional<Cuenta> resultado = cuentaRepository.findById(cuentaGuardada.getId());

		assertTrue(resultado.isPresent());
		Cuenta cuentaEncontrada = resultado.orElseThrow();
		assertEquals("1234567890", cuentaEncontrada.getNumero());
		assertEquals("Ana Lopez", cuentaEncontrada.getTitular());
		assertEquals(new BigDecimal("125.50"), cuentaEncontrada.getSaldo());
		assertEquals(EstatusCuenta.ACTIVA, cuentaEncontrada.getEstatus());
	}

	@Test
	void buscarPorNumeroEncuentraLaCuenta() {
		cuentaRepository.save(nuevaCuenta());
		entityManager.flush();
		entityManager.clear();

		Optional<Cuenta> resultado = cuentaRepository.findByNumero("1234567890");

		assertTrue(resultado.isPresent());
		assertEquals("Ana Lopez", resultado.orElseThrow().getTitular());
		assertFalse(cuentaRepository.findByNumero("0000000000").isPresent());
	}

	@Test
	void eliminarQuitaLaCuentaDeLaBase() {
		Cuenta cuentaGuardada = cuentaRepository.save(nuevaCuenta());
		cuentaRepository.deleteById(cuentaGuardada.getId());
		entityManager.flush();
		entityManager.clear();

		assertTrue(cuentaRepository.findById(cuentaGuardada.getId()).isEmpty());
	}

	private Cuenta nuevaCuenta() {
		return new Cuenta("1234567890", "Ana Lopez", new BigDecimal("125.50"));
	}
}
