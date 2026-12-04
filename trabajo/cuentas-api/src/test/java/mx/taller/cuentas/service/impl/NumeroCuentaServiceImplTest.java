package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class NumeroCuentaServiceImplTest {

	private NumeroCuentaServiceImpl service;

	@BeforeEach
        @SuppressWarnings("unused")
	void setUp() { // Can be false warning bc I don't call it myself, it's called by JUnit.
		service = new NumeroCuentaServiceImpl();
	}

	@Test
	void siguienteDevuelveNumeroDeDiezDigitos() {
		String numero = service.siguiente();

		assertTrue(numero.matches("\\d{10}"));
	}

	@Test
	void siguientesNumerosSonDistintosYConsecutivos() {
		String primero = service.siguiente();
		String segundo = service.siguiente();

		assertNotEquals(primero, segundo);
		assertEquals(Long.parseLong(primero) + 1, Long.parseLong(segundo));
	}
}
