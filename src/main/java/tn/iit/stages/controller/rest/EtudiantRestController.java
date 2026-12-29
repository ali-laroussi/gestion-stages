package tn.iit.stages.controller.rest;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
import tn.iit.stages.dto.StageDto;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.mapper.DtoMapper;
import tn.iit.stages.service.EtudiantService;
import tn.iit.stages.service.StageService;
import tn.iit.stages.service.SuiviService;

import java.util.List;

@RestController
@RequestMapping("/api/etudiant")
public class EtudiantRestController {

    private final EtudiantService etudiantService;
    private final StageService stageService;
    private final SuiviService suiviService;
    private final DtoMapper mapper;

    public EtudiantRestController(EtudiantService etudiantService,
                                  StageService stageService,
                                  SuiviService suiviService,
                                  DtoMapper mapper) {
        this.etudiantService = etudiantService;
        this.stageService = stageService;
        this.suiviService = suiviService;
        this.mapper = mapper;
    }

    @GetMapping("/profil")
    public EtudiantDto profil(HttpSession session) {
        return mapper.toDto(etudiantCourant(session));
    }

    @GetMapping("/stage")
    public StageDto stage(HttpSession session) {
        return mapper.toDto(stageService.trouverParEtudiantId(etudiantCourant(session).getId()));
    }

    @GetMapping("/etapes")
    public List<EtapeDto> etapes(HttpSession session) {
        Stage stage = stageService.trouverParEtudiantId(etudiantCourant(session).getId());
        return suiviService.listerEtapes(stage.getId()).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/avancements")
    public List<AvancementDto> avancements(HttpSession session) {
        Stage stage = stageService.trouverParEtudiantId(etudiantCourant(session).getId());
        return suiviService.listerAvancements(stage.getId()).stream().map(mapper::toDto).toList();
    }

    @PostMapping("/avancements")
    @ResponseStatus(HttpStatus.CREATED)
    public AvancementDto declarerAvancement(@Valid @RequestBody AvancementDto dto, HttpSession session) {
        return mapper.toDto(suiviService.declarerAvancement(etudiantCourant(session).getId(),
                dto.getDescription(), dto.getPourcentage()));
    }

    @GetMapping("/livrables")
    public List<LivrableDto> livrables(HttpSession session) {
        Stage stage = stageService.trouverParEtudiantId(etudiantCourant(session).getId());
        return suiviService.listerLivrables(stage.getId()).stream().map(mapper::toDto).toList();
    }

    @PostMapping("/livrables")
    @ResponseStatus(HttpStatus.CREATED)
    public LivrableDto deposerLivrable(@Valid @RequestBody LivrableDto dto, HttpSession session) {
        return mapper.toDto(suiviService.deposerLivrable(etudiantCourant(session).getId(),
                dto.getTitre(), dto.getLien(), dto.getDescription()));
    }

    @GetMapping("/observations")
    public List<ObservationDto> observations(HttpSession session) {
        return suiviService.listerObservationsEtudiant(etudiantCourant(session).getId())
                .stream().map(mapper::toDto).toList();
    }

    private Etudiant etudiantCourant(HttpSession session) {
        return etudiantService.trouverParUtilisateurId(SessionHelper.courant(session).getId());
    }
}
