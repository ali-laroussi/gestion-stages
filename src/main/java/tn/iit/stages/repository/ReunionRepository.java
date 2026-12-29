package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Reunion;

import java.util.List;

public interface ReunionRepository extends JpaRepository<Reunion, Long> {

    List<Reunion> findByEnseignantIdOrderByDateHeureDesc(Long enseignantId);

    List<Reunion> findByEtudiantIdOrderByDateHeureDesc(Long etudiantId);
}
