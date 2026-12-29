package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.EtapeSuivi;
import tn.iit.stages.entity.StatutEtape;

import java.util.List;

public interface EtapeSuiviRepository extends JpaRepository<EtapeSuivi, Long> {

    List<EtapeSuivi> findByStageIdOrderByOrdreAsc(Long stageId);

    long countByStatut(StatutEtape statut);
}
