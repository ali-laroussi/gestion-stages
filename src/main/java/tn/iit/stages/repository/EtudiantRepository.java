package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Etudiant;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByUtilisateurId(Long utilisateurId);

    Optional<Etudiant> findByUtilisateurEmail(String email);

    List<Etudiant> findByEnseignantId(Long enseignantId);

    List<Etudiant> findByEnseignantIsNull();

    long countByEnseignantIsNull();
}
