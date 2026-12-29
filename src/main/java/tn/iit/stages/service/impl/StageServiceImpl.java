package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.entity.Entreprise;
import tn.iit.stages.entity.EtapeSuivi;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.StatutStage;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.exception.ResourceNotFoundException;
import tn.iit.stages.repository.EntrepriseRepository;
import tn.iit.stages.repository.EtudiantRepository;
import tn.iit.stages.repository.StageRepository;
import tn.iit.stages.service.StageService;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class StageServiceImpl implements StageService {

    private final StageRepository stageRepository;
    private final EtudiantRepository etudiantRepository;
    private final EntrepriseRepository entrepriseRepository;

    public StageServiceImpl(StageRepository stageRepository,
                            EtudiantRepository etudiantRepository,
                            EntrepriseRepository entrepriseRepository) {
        this.stageRepository = stageRepository;
        this.etudiantRepository = etudiantRepository;
        this.entrepriseRepository = entrepriseRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stage> lister() {
        return stageRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Stage trouverParId(Long id) {
        return stageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stage introuvable : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Stage trouverParEtudiantId(Long etudiantId) {
        return stageRepository.findByEtudiantId(etudiantId)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun stage pour cet etudiant."));
    }

    @Override
    public Stage creer(Long etudiantId, Long entrepriseId, String sujet, LocalDate dateDebut, LocalDate dateFin) {
        if (dateFin.isBefore(dateDebut)) {
            throw new BusinessException("La date de fin doit etre apres la date de debut.");
        }
        if (stageRepository.existsByEtudiantId(etudiantId)) {
            throw new BusinessException("Cet etudiant a deja un stage.");
        }
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new ResourceNotFoundException("Etudiant introuvable : " + etudiantId));
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise introuvable : " + entrepriseId));

        Stage stage = new Stage();
        stage.setEtudiant(etudiant);
        stage.setEntreprise(entreprise);
        stage.setSujet(sujet);
        stage.setDateDebut(dateDebut);
        stage.setDateFin(dateFin);
        stage.setStatut(StatutStage.EN_ATTENTE);
        ajouterEtapesParDefaut(stage);
        return stageRepository.save(stage);
    }

    @Override
    public Stage modifier(Long id, Long entrepriseId, String sujet, LocalDate dateDebut, LocalDate dateFin, StatutStage statut) {
        if (dateFin.isBefore(dateDebut)) {
            throw new BusinessException("La date de fin doit etre apres la date de debut.");
        }
        Stage stage = trouverParId(id);
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise introuvable : " + entrepriseId));
        stage.setEntreprise(entreprise);
        stage.setSujet(sujet);
        stage.setDateDebut(dateDebut);
        stage.setDateFin(dateFin);
        stage.setStatut(statut);
        return stageRepository.save(stage);
    }

    @Override
    public void supprimer(Long id) {
        Stage stage = trouverParId(id);
        stageRepository.delete(stage);
    }

    private void ajouterEtapesParDefaut(Stage stage) {
        stage.getEtapes().add(new EtapeSuivi("Convention signee", "Depot de la convention de stage.", 1, stage));
        stage.getEtapes().add(new EtapeSuivi("Debut du stage", "Prise de poste dans l'entreprise.", 2, stage));
        stage.getEtapes().add(new EtapeSuivi("Rapport intermediaire", "Premier bilan des travaux.", 3, stage));
        stage.getEtapes().add(new EtapeSuivi("Rapport final", "Remise du rapport et des livrables.", 4, stage));
    }
}
