package mx.taller.cuentas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas.model.Beneficiario;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {
}