package tn.iit.stages.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tn.iit.stages.entity.Entreprise;
import tn.iit.stages.entity.Enseignant;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Role;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.StatutEtape;
import tn.iit.stages.entity.StatutStage;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.repository.UtilisateurRepository;
import tn.iit.stages.service.EnseignantService;
import tn.iit.stages.service.EntrepriseService;
import tn.iit.stages.service.EtudiantService;
import tn.iit.stages.service.StageService;
import tn.iit.stages.service.SuiviService;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final EntrepriseService entrepriseService;
    private final StageService stageService;
    private final SuiviService suiviService;

    public DataInitializer(UtilisateurRepository utilisateurRepository,
                           EtudiantService etudiantService,
                           EnseignantService enseignantService,
                           EntrepriseService entrepriseService,
                           StageService stageService,
                           SuiviService suiviService) {
        this.utilisateurRepository = utilisateurRepository;
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.entrepriseService = entrepriseService;
        this.stageService = stageService;
        this.suiviService = suiviService;
    }

    @Override
    public void run(String... args) {
        if (utilisateurRepository.count() > 0) {
            return;
        }

        utilisateurRepository.save(new Utilisateur("Admin", "Pedagogique", "admin@iit.tn", "admin123", Role.ADMIN));

        Enseignant dupont = enseignantService.creer("Dupont", "Marie", "marie.dupont@iit.tn", "ens123");
        Enseignant martin = enseignantService.creer("Martin", "Paul", "paul.martin@iit.tn", "ens123");

        Etudiant amira = etudiantService.creer("Ben Ali", "Amira", "amira.benali@iit.tn", "etu123", "Informatique");
        Etudiant yassine = etudiantService.creer("Trabelsi", "Yassine", "yassine.trabelsi@iit.tn", "etu123", "Informatique");
        etudiantService.creer("Gharbi", "Nour", "nour.gharbi@iit.tn", "etu123", "Reseaux");

        etudiantService.affecterEnseignant(amira.getId(), dupont.getId());
        etudiantService.affecterEnseignant(yassine.getId(), martin.getId());

        Entreprise tech = new Entreprise();
        tech.setNom("TechNova");
        tech.setAdresse("12 rue de l'Innovation, Tunis");
        tech.setEmail("contact@technova.tn");
        tech.setTelephone("71111222");
        tech.setSecteur("Informatique");
        tech = entrepriseService.creer(tech);

        Entreprise data = new Entreprise();
        data.setNom("DataSoft");
        data.setAdresse("5 avenue Habib Bourguiba, Sfax");
        data.setEmail("rh@datasoft.tn");
        data.setTelephone("74222333");
        data.setSecteur("Data");
        data = entrepriseService.creer(data);

        Stage stageAmira = stageService.creer(amira.getId(), tech.getId(),
                "Application de suivi interne", LocalDate.now().minusDays(20), LocalDate.now().plusDays(40));
        stageService.modifier(stageAmira.getId(), tech.getId(), stageAmira.getSujet(),
                stageAmira.getDateDebut(), stageAmira.getDateFin(), StatutStage.EN_COURS);

        stageService.creer(yassine.getId(), data.getId(),
                "Tableau de bord commercial", LocalDate.now().plusDays(5), LocalDate.now().plusDays(65));

        suiviService.changerStatutEtape(stageAmira.getEtapes().get(0).getId(), dupont.getId(), StatutEtape.VALIDEE);
        suiviService.creerReunion(dupont.getId(), amira.getId(),
                LocalDateTime.now().minusDays(3).withHour(10).withMinute(0).withSecond(0).withNano(0),
                "Point d'avancement", "Le travail avance correctement.");
        suiviService.ajouterObservation(dupont.getId(), amira.getId(),
                "Bonne prise en main du sujet.", "Continuer la documentation.");
        suiviService.declarerAvancement(amira.getId(), "Maquette de l'application terminee.", 35);
        suiviService.deposerLivrable(amira.getId(), "Cahier des charges",
                "https://exemple.tn/cdc-amira", "Premiere version du cahier des charges.");
    }
}
