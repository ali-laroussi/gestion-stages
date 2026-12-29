package tn.iit.stages.service;

import tn.iit.stages.entity.Avancement;
import tn.iit.stages.entity.EtapeSuivi;
import tn.iit.stages.entity.Livrable;
import tn.iit.stages.entity.Observation;
import tn.iit.stages.entity.Reunion;
import tn.iit.stages.entity.StatutEtape;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface SuiviService {

    List<Reunion> listerReunionsEnseignant(Long enseignantId);

    List<Reunion> listerReunionsEtudiant(Long etudiantId);

    Reunion creerReunion(Long enseignantId, Long etudiantId, LocalDateTime dateHeure, String sujet, String compteRendu);

    Reunion modifierReunion(Long reunionId, Long enseignantId, LocalDateTime dateHeure, String sujet, String compteRendu);

    void supprimerReunion(Long reunionId, Long enseignantId);

    List<Observation> listerObservationsEnseignant(Long enseignantId);

    List<Observation> listerObservationsEtudiant(Long etudiantId);

    Observation ajouterObservation(Long enseignantId, Long etudiantId, String contenu, String recommandation);

    List<EtapeSuivi> listerEtapes(Long stageId);

    EtapeSuivi changerStatutEtape(Long etapeId, Long enseignantId, StatutEtape statut);

    List<Avancement> listerAvancements(Long stageId);

    Avancement declarerAvancement(Long etudiantId, String description, Integer pourcentage);

    List<Livrable> listerLivrables(Long stageId);

    Livrable deposerLivrable(Long etudiantId, String titre, String lien, String description);
}
