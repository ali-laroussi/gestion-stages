package tn.iit.stages.controller.rest;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.iit.stages.config.SessionHelper;
import tn.iit.stages.dto.AvancementDto;
import tn.iit.stages.dto.EtapeDto;
import tn.iit.stages.dto.EtudiantDto;
import tn.iit.stages.dto.LivrableDto;
import tn.iit.stages.dto.ObservationDto;
import tn.iit.stages.dto.ReunionDto;
import tn.iit.stages.dto.StageDto;
import tn.iit.stages.dto.StatutEtapeRequest;
import tn.iit.stages.entity.Enseignant;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.mapper.DtoMapper;
import tn.iit.stages.service.EnseignantService;
import tn.iit.stages.service.EtudiantService;
import tn.iit.stages.service.StageService;
import tn.iit.stages.service.SuiviService;

import java.util.List;

@RestController
@RequestMapping("/api/enseignant")
public class EnseignantRestController {

    private final EnseignantService enseignantService;
    private final EtudiantService etudiantService;
    private final StageService stageService;
    private final SuiviService suiviService;
    private final DtoMapper mapper;

    public EnseignantRestController(EnseignantService enseignantService,
                                    EtudiantService etudiantService,
                                    StageService stageService,
                                    SuiviService suiviService,
                                    DtoMapper mapper) {
        this.enseignantService = enseignantService;
        this.etudiantService = etudiantService;
        this.stageService = stageService;
        this.suiviService = suiviService;
        this.mapper = mapper;
    }

    @GetMapping("/etudiants")
    public List<EtudiantDto> etudiants(HttpSession session) {
        return etudiantService.listerParEnseignant(enseignantCourant(session).getId())
                .stream().map(mapper::toDto).toList();
    }

    @GetMapping("/etudiants/{id}/stage")
    public StageDto stageEtudiant(@PathVariable Long id, HttpSession session) {
        verifierAffectation(enseignantCourant(session).getId(), id);
        Stage stage = stageService.trouverParEtudiantId(id);
        return mapper.toDto(stage);
    }

    @GetMapping("/etudiants/{id}/etapes")
    public List<EtapeDto> etapes(@PathVariable Long id, HttpSession session) {
        verifierAffectation(enseignantCourant(session).getId(), id);
        Stage stage = stageService.trouverParEtudiantId(id);
        return suiviService.listerEtapes(stage.getId()).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/etudiants/{id}/avancements")
    public List<AvancementDto> avancements(@PathVariable Long id, HttpSession session) {
        verifierAffectation(enseignantCourant(session).getId(), id);
        Stage stage = stageService.trouverParEtudiantId(id);
        return suiviService.listerAvancements(stage.getId()).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/etudiants/{id}/livrables")
    public List<LivrableDto> livrables(@PathVariable Long id, HttpSession session) {
        verifierAffectation(enseignantCourant(session).getId(), id);
        Stage stage = stageService.trouverParEtudiantId(id);
        return suiviService.listerLivrables(stage.getId()).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/etudiants/{id}/observations")
    public List<ObservationDto> observationsEtudiant(@PathVariable Long id, HttpSession session) {
        verifierAffectation(enseignantCourant(session).getId(), id);
        return suiviService.listerObservationsEtudiant(id).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/reunions")
    public List<ReunionDto> reunions(HttpSession session) {
        return suiviService.listerReunionsEnseignant(enseignantCourant(session).getId())
                .stream().map(mapper::toDto).toList();
    }

    @PostMapping("/reunions")
    @ResponseStatus(HttpStatus.CREATED)
    public ReunionDto creerReunion(@Valid @RequestBody ReunionDto dto, HttpSession session) {
        return mapper.toDto(suiviService.creerReunion(enseignantCourant(session).getId(),
                dto.getEtudiantId(), dto.getDateHeure(), dto.getSujet(), dto.getCompteRendu()));
    }

    @PutMapping("/reunions/{id}")
    public ReunionDto modifierReunion(@PathVariable Long id, @Valid @RequestBody ReunionDto dto, HttpSession session) {
        return mapper.toDto(suiviService.modifierReunion(id, enseignantCourant(session).getId(),
                dto.getDateHeure(), dto.getSujet(), dto.getCompteRendu()));
    }

    @DeleteMapping("/reunions/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerReunion(@PathVariable Long id, HttpSession session) {
        suiviService.supprimerReunion(id, enseignantCourant(session).getId());
    }

    @GetMapping("/observations")
    public List<ObservationDto> observations(HttpSession session) {
        return suiviService.listerObservationsEnseignant(enseignantCourant(session).getId())
                .stream().map(mapper::toDto).toList();
    }

    @PostMapping("/observations")
    @ResponseStatus(HttpStatus.CREATED)
    public ObservationDto ajouterObservation(@Valid @RequestBody ObservationDto dto, HttpSession session) {
        return mapper.toDto(suiviService.ajouterObservation(enseignantCourant(session).getId(),
                dto.getEtudiantId(), dto.getContenu(), dto.getRecommandation()));
    }

    @PutMapping("/etapes/{id}")
    public EtapeDto changerEtape(@PathVariable Long id, @Valid @RequestBody StatutEtapeRequest request, HttpSession session) {
        return mapper.toDto(suiviService.changerStatutEtape(id, enseignantCourant(session).getId(), request.getStatut()));
    }

    private Enseignant enseignantCourant(HttpSession session) {
        return enseignantService.trouverParUtilisateurId(SessionHelper.courant(session).getId());
    }

    private void verifierAffectation(Long enseignantId, Long etudiantId) {
        Etudiant etudiant = etudiantService.trouverParId(etudiantId);
        if (etudiant.getEnseignant() == null || !etudiant.getEnseignant().getId().equals(enseignantId)) {
            throw new BusinessException("Cet etudiant n'est pas affecte a cet enseignant.");
        }
    }
}
