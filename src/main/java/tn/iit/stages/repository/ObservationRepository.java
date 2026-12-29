package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Observation;

import java.util.List;

public interface ObservationRepository extends JpaRepository<Observation, Long> {

    List<Observation> findByEnseignantIdOrderByDateDesc(Long enseignantId);

    List<Observation> findByEtudiantIdOrderByDateDesc(Long etudiantId);
}
