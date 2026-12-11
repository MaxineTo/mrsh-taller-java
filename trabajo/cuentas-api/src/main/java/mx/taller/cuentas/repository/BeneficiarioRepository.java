package mx.taller.cuentas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas.model.Beneficiario;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

	Optional<Beneficiario> findByAlias(String alias);
}