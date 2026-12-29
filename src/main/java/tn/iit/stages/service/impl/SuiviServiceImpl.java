package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.entity.Avancement;
import tn.iit.stages.entity.Enseignant;
import tn.iit.stages.entity.EtapeSuivi;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Livrable;
import tn.iit.stages.entity.Observation;
import tn.iit.stages.entity.Reunion;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.StatutEtape;
import tn.iit.stages.entity.StatutStage;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.exception.ResourceNotFoundException;
import tn.iit.stages.repository.AvancementRepository;
import tn.iit.stages.repository.EtapeSuiviRepository;
import tn.iit.stages.repository.LivrableRepository;
import tn.iit.stages.repository.ObservationRepository;
import tn.iit.stages.repository.ReunionRepository;
import tn.iit.stages.repository.StageRepository;
import tn.iit.stages.service.EnseignantService;
import tn.iit.stages.service.EtudiantService;
import tn.iit.stages.service.NotificationService;
import tn.iit.stages.service.SuiviService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SuiviServiceImpl implements SuiviService {

    private final ReunionRepository reunionRepository;
    private final ObservationRepository observationRepository;
    private final EtapeSuiviRepository etapeSuiviRepository;
    private final AvancementRepository avancementRepository;
    private final LivrableRepository livrableRepository;
    private final StageRepository stageRepository;
    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final NotificationService notificationService;

    public SuiviServiceImpl(ReunionRepository reunionRepository,
                            ObservationRepository observationRepository,
                            EtapeSuiviRepository etapeSuiviRepository,
                            AvancementRepository avancementRepository,
                            LivrableRepository livrableRepository,
                            StageRepository stageRepository,
                            EtudiantService etudiantService,
                            EnseignantService enseignantService,
                            NotificationService notificationService) {
        this.reunionRepository = reunionRepository;
        this.observationRepository = observationRepository;
        this.etapeSuiviRepository = etapeSuiviRepository;
        this.avancementRepository = avancementRepository;
        this.livrableRepository = livrableRepository;
        this.stageRepository = stageRepository;
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reunion> listerReunionsEnseignant(Long enseignantId) {
        return reunionRepository.findByEnseignantIdOrderByDateHeureDesc(enseignantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reunion> listerReunionsEtudiant(Long etudiantId) {
        return reunionRepository.findByEtudiantIdOrderByDateHeureDesc(etudiantId);
    }

    @Override
    public Reunion creerReunion(Long enseignantId, Long etudiantId, LocalDateTime dateHeure, String sujet, String compteRendu) {
        Enseignant enseignant = enseignantService.trouverParId(enseignantId);
        Etudiant etudiant = verifierAffectation(enseignantId, etudiantId);
        Reunion reunion = new Reunion();
        reunion.setEnseignant(enseignant);
        reunion.setEtudiant(etudiant);
        reunion.setDateHeure(dateHeure);
        reunion.setSujet(sujet);
        reunion.setCompteRendu(compteRendu);
        Reunion enregistree = reunionRepository.save(reunion);
        notificationService.notifier(etudiant.getUtilisateur(),
                "Votre encadrant a planifie une reunion : " + sujet);
        return enregistree;
    }

    @Override
    public Reunion modifierReunion(Long reunionId, Long enseignantId, LocalDateTime dateHeure, String sujet, String compteRendu) {
        Reunion reunion = trouverReunion(reunionId);
        verifierProprietaireReunion(reunion, enseignantId);
        reunion.setDateHeure(dateHeure);
        reunion.setSujet(sujet);
        reunion.setCompteRendu(compteRendu);
        Reunion enregistree = reunionRepository.save(reunion);
        notificationService.notifier(reunion.getEtudiant().getUtilisateur(),
                "Votre encadrant a modifie la reunion : " + sujet);
        return enregistree;
    }

    @Override
    public void supprimerReunion(Long reunionId, Long enseignantId) {
        Reunion reunion = trouverReunion(reunionId);
        verifierProprietaireReunion(reunion, enseignantId);
        notificationService.notifier(reunion.getEtudiant().getUtilisateur(),
                "Votre encadrant a annule la reunion : " + reunion.getSujet());
        reunionRepository.delete(reunion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Observation> listerObservationsEnseignant(Long enseignantId) {
        return observationRepository.findByEnseignantIdOrderByDateDesc(enseignantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Observation> listerObservationsEtudiant(Long etudiantId) {
        return observationRepository.findByEtudiantIdOrderByDateDesc(etudiantId);
    }

    @Override
    public Observation ajouterObservation(Long enseignantId, Long etudiantId, String contenu, String recommandation) {
        Enseignant enseignant = enseignantService.trouverParId(enseignantId);
        Etudiant etudiant = verifierAffectation(enseignantId, etudiantId);
        Observation observation = new Observation();
        observation.setEnseignant(enseignant);
        observation.setEtudiant(etudiant);
        observation.setDate(LocalDate.now());
        observation.setContenu(contenu);
        observation.setRecommandation(recommandation);
        Observation enregistree = observationRepository.save(observation);
        notificationService.notifier(etudiant.getUtilisateur(),
                "Votre encadrant a ajoute une observation.");
        return enregistree;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EtapeSuivi> listerEtapes(Long stageId) {
        return etapeSuiviRepository.findByStageIdOrderByOrdreAsc(stageId);
    }

    @Override
    public EtapeSuivi changerStatutEtape(Long etapeId, Long enseignantId, StatutEtape statut) {
        EtapeSuivi etape = etapeSuiviRepository.findById(etapeId)
                .orElseThrow(() -> new ResourceNotFoundException("Etape introuvable : " + etapeId));
        Etudiant etudiant = etape.getStage().getEtudiant();
        verifierAffectation(enseignantId, etudiant.getId());
        etape.setStatut(statut);
        etapeSuiviRepository.save(etape);
        if (statut == StatutEtape.EN_COURS && etape.getStage().getStatut() == StatutStage.EN_ATTENTE) {
            etape.getStage().setStatut(StatutStage.EN_COURS);
        }
        if (statut == StatutEtape.VALIDEE && toutesEtapesValidees(etape.getStage().getId())) {
            etape.getStage().setStatut(StatutStage.TERMINE);
        }
        notificationService.notifier(etudiant.getUtilisateur(),
                "Votre encadrant a mis a jour l'etape \"" + etape.getTitre() + "\" : " + statut);
        return etape;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Avancement> listerAvancements(Long stageId) {
        return avancementRepository.findByStageIdOrderByDateDesc(stageId);
    }

    @Override
    public Avancement declarerAvancement(Long etudiantId, String description, Integer pourcentage) {
        Stage stage = trouverStageEtudiant(etudiantId);
        Avancement avancement = new Avancement();
        avancement.setStage(stage);
        avancement.setDate(LocalDate.now());
        avancement.setDescription(description);
        avancement.setPourcentage(pourcentage);
        if (stage.getStatut() == StatutStage.EN_ATTENTE) {
            stage.setStatut(StatutStage.EN_COURS);
            stageRepository.save(stage);
        }
        Avancement enregistre = avancementRepository.save(avancement);
        Etudiant etudiant = etudiantService.trouverParId(etudiantId);
        if (etudiant.getEnseignant() != null) {
            notificationService.notifier(etudiant.getEnseignant().getUtilisateur(),
                    etudiant.getUtilisateur().getNomComplet() + " a declare un avancement de " + pourcentage + "%.");
        }
        return enregistre;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Livrable> listerLivrables(Long stageId) {
        return livrableRepository.findByStageIdOrderByDateDepotDesc(stageId);
    }

    @Override
    public Livrable deposerLivrable(Long etudiantId, String titre, String lien, String description) {
        Stage stage = trouverStageEtudiant(etudiantId);
        Livrable livrable = new Livrable();
        livrable.setStage(stage);
        livrable.setTitre(titre);
        livrable.setLien(lien);
        livrable.setDescription(description);
        livrable.setDateDepot(LocalDate.now());
        Livrable enregistre = livrableRepository.save(livrable);
        Etudiant etudiant = etudiantService.trouverParId(etudiantId);
        if (etudiant.getEnseignant() != null) {
            notificationService.notifier(etudiant.getEnseignant().getUtilisateur(),
                    etudiant.getUtilisateur().getNomComplet() + " a depose le livrable : " + titre);
        }
        return enregistre;
    }

    private Etudiant verifierAffectation(Long enseignantId, Long etudiantId) {
        Etudiant etudiant = etudiantService.trouverParId(etudiantId);
        if (etudiant.getEnseignant() == null || !etudiant.getEnseignant().getId().equals(enseignantId)) {
            throw new BusinessException("Cet etudiant n'est pas affecte a cet enseignant.");
        }
        return etudiant;
    }

    private Reunion trouverReunion(Long reunionId) {
        return reunionRepository.findById(reunionId)
                .orElseThrow(() -> new ResourceNotFoundException("Reunion introuvable : " + reunionId));
    }

    private void verifierProprietaireReunion(Reunion reunion, Long enseignantId) {
        if (!reunion.getEnseignant().getId().equals(enseignantId)) {
            throw new BusinessException("Cette reunion n'appartient pas a cet enseignant.");
        }
    }

    private Stage trouverStageEtudiant(Long etudiantId) {
        return stageRepository.findByEtudiantId(etudiantId)
                .orElseThrow(() -> new BusinessException("Aucun stage n'est encore cree pour cet etudiant."));
    }

    private boolean toutesEtapesValidees(Long stageId) {
        return etapeSuiviRepository.findByStageIdOrderByOrdreAsc(stageId).stream()
                .allMatch(etape -> etape.getStatut() == StatutEtape.VALIDEE);
    }
}
