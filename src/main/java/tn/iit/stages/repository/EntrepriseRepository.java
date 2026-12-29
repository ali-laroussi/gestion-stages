package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Entreprise;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
}
