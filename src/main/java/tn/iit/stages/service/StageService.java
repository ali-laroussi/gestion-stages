package tn.iit.stages.service;

import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.StatutStage;

import java.time.LocalDate;
import java.util.List;

public interface StageService {

    List<Stage> lister();

    Stage trouverParId(Long id);

    Stage trouverParEtudiantId(Long etudiantId);

    Stage creer(Long etudiantId, Long entrepriseId, String sujet, LocalDate dateDebut, LocalDate dateFin);

    Stage modifier(Long id, Long entrepriseId, String sujet, LocalDate dateDebut, LocalDate dateFin, StatutStage statut);

    void supprimer(Long id);
}
