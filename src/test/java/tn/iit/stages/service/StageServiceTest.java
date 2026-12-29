package tn.iit.stages.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.entity.Entreprise;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.exception.BusinessException;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class StageServiceTest {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private EntrepriseService entrepriseService;

    @Autowired
    private StageService stageService;

    @Test
    void doitCreerUnStageAvecLesEtapesParDefaut() {
        Etudiant etudiant = etudiantService.creer("Test", "Etudiant", "stage.service@test.tn", "etu123", "Informatique");
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Entreprise Test");
        entreprise.setAdresse("Tunis");
        entreprise = entrepriseService.creer(entreprise);

        Stage stage = stageService.creer(etudiant.getId(), entreprise.getId(),
                "Sujet de test", LocalDate.now(), LocalDate.now().plusMonths(1));

        assertEquals(4, stage.getEtapes().size());
    }

    @Test
    void doitRefuserDeuxStagesPourLeMemeEtudiant() {
        Etudiant etudiant = etudiantService.creer("Test", "Double", "double.stage@test.tn", "etu123", "Informatique");
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Entreprise Double");
        entreprise.setAdresse("Sfax");
        Entreprise entrepriseSauvee = entrepriseService.creer(entreprise);

        stageService.creer(etudiant.getId(), entrepriseSauvee.getId(),
                "Premier sujet", LocalDate.now(), LocalDate.now().plusMonths(1));

        assertThrows(BusinessException.class, () -> stageService.creer(etudiant.getId(), entrepriseSauvee.getId(),
                "Deuxieme sujet", LocalDate.now(), LocalDate.now().plusMonths(1)));
    }
}
