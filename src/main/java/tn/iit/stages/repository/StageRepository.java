package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.StatutStage;

import java.util.List;
import java.util.Optional;

public interface StageRepository extends JpaRepository<Stage, Long> {

    Optional<Stage> findByEtudiantId(Long etudiantId);

    List<Stage> findByStatut(StatutStage statut);

    long countByStatut(StatutStage statut);

    boolean existsByEtudiantId(Long etudiantId);

    boolean existsByEntrepriseId(Long entrepriseId);
}
