package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.dto.StatistiqueDto;
import tn.iit.stages.entity.StatutEtape;
import tn.iit.stages.entity.StatutStage;
import tn.iit.stages.repository.EntrepriseRepository;
import tn.iit.stages.repository.EnseignantRepository;
import tn.iit.stages.repository.EtapeSuiviRepository;
import tn.iit.stages.repository.EtudiantRepository;
import tn.iit.stages.repository.StageRepository;
import tn.iit.stages.service.StatistiqueService;

@Service
@Transactional(readOnly = true)
public class StatistiqueServiceImpl implements StatistiqueService {

    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final StageRepository stageRepository;
    private final EtapeSuiviRepository etapeSuiviRepository;

    public StatistiqueServiceImpl(EtudiantRepository etudiantRepository,
                                  EnseignantRepository enseignantRepository,
                                  EntrepriseRepository entrepriseRepository,
                                  StageRepository stageRepository,
                                  EtapeSuiviRepository etapeSuiviRepository) {
        this.etudiantRepository = etudiantRepository;
        this.enseignantRepository = enseignantRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.stageRepository = stageRepository;
        this.etapeSuiviRepository = etapeSuiviRepository;
    }

    @Override
    public StatistiqueDto calculer() {
        StatistiqueDto dto = new StatistiqueDto();
        dto.setNbEtudiants(etudiantRepository.count());
        dto.setNbEnseignants(enseignantRepository.count());
        dto.setNbEntreprises(entrepriseRepository.count());
        dto.setNbStages(stageRepository.count());
        dto.setStagesEnAttente(stageRepository.countByStatut(StatutStage.EN_ATTENTE));
        dto.setStagesEnCours(stageRepository.countByStatut(StatutStage.EN_COURS));
        dto.setStagesTermines(stageRepository.countByStatut(StatutStage.TERMINE));
        dto.setEtudiantsSansEncadrant(etudiantRepository.countByEnseignantIsNull());
        dto.setEtapesValidees(etapeSuiviRepository.countByStatut(StatutEtape.VALIDEE));
        dto.setEtapesEnCours(etapeSuiviRepository.countByStatut(StatutEtape.EN_COURS));
        return dto;
    }
}
