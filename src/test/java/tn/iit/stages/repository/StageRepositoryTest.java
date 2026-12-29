package tn.iit.stages.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import tn.iit.stages.entity.Entreprise;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Role;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.StatutStage;
import tn.iit.stages.entity.Utilisateur;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class StageRepositoryTest {

    @Autowired
    private StageRepository stageRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private EntrepriseRepository entrepriseRepository;

    @Test
    void doitPersisterUnStageEtLeRetrouverParEtudiant() {
        Etudiant etudiant = etudiantRepository.save(new Etudiant("Informatique",
                new Utilisateur("Ben Ali", "Amira", "amira.stage@test.tn", "etu123", Role.ETUDIANT)));

        Entreprise entreprise = new Entreprise();
        entreprise.setNom("TechNova");
        entreprise.setAdresse("Tunis");
        entreprise = entrepriseRepository.save(entreprise);

        Stage stage = new Stage();
        stage.setSujet("Application de suivi");
        stage.setDateDebut(LocalDate.now());
        stage.setDateFin(LocalDate.now().plusMonths(2));
        stage.setStatut(StatutStage.EN_COURS);
        stage.setEtudiant(etudiant);
        stage.setEntreprise(entreprise);
        stageRepository.save(stage);

        assertTrue(stageRepository.findByEtudiantId(etudiant.getId()).isPresent());
        assertEquals(1, stageRepository.countByStatut(StatutStage.EN_COURS));
        assertTrue(stageRepository.existsByEntrepriseId(entreprise.getId()));
    }
}
