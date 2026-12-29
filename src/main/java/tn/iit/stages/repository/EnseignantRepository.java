package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Enseignant;

import java.util.Optional;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

    Optional<Enseignant> findByUtilisateurId(Long utilisateurId);

    Optional<Enseignant> findByUtilisateurEmail(String email);
}
