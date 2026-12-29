package tn.iit.stages.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.stages.entity.Avancement;

import java.util.List;

public interface AvancementRepository extends JpaRepository<Avancement, Long> {

    List<Avancement> findByStageIdOrderByDateDesc(Long stageId);
}
