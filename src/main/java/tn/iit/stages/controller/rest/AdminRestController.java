package tn.iit.stages.controller.rest;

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
import tn.iit.stages.dto.AffectationDto;
import tn.iit.stages.dto.EnseignantDto;
import tn.iit.stages.dto.EntrepriseDto;
import tn.iit.stages.dto.EtudiantDto;
import tn.iit.stages.dto.StageDto;
import tn.iit.stages.dto.StatistiqueDto;
import tn.iit.stages.entity.StatutStage;
import tn.iit.stages.mapper.DtoMapper;
import tn.iit.stages.service.EnseignantService;
import tn.iit.stages.service.EntrepriseService;
import tn.iit.stages.service.EtudiantService;
import tn.iit.stages.service.StageService;
import tn.iit.stages.service.StatistiqueService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminRestController {

    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final EntrepriseService entrepriseService;
    private final StageService stageService;
    private final StatistiqueService statistiqueService;
    private final DtoMapper mapper;

    public AdminRestController(EtudiantService etudiantService,
                               EnseignantService enseignantService,
                               EntrepriseService entrepriseService,
                               StageService stageService,
                               StatistiqueService statistiqueService,
                               DtoMapper mapper) {
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.entrepriseService = entrepriseService;
        this.stageService = stageService;
        this.statistiqueService = statistiqueService;
        this.mapper = mapper;
    }

    @GetMapping("/statistiques")
    public StatistiqueDto statistiques() {
        return statistiqueService.calculer();
    }

    @GetMapping("/etudiants")
    public List<EtudiantDto> etudiants() {
        return etudiantService.lister().stream().map(mapper::toDto).toList();
    }

    @PostMapping("/etudiants")
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantDto creerEtudiant(@Valid @RequestBody EtudiantDto dto) {
        return mapper.toDto(etudiantService.creer(dto.getNom(), dto.getPrenom(), dto.getEmail(),
                dto.getMotDePasse(), dto.getFiliere()));
    }

    @PutMapping("/etudiants/{id}")
    public EtudiantDto modifierEtudiant(@PathVariable Long id, @Valid @RequestBody EtudiantDto dto) {
        return mapper.toDto(etudiantService.modifier(id, dto.getNom(), dto.getPrenom(), dto.getEmail(),
                dto.getMotDePasse(), dto.getFiliere()));
    }

    @DeleteMapping("/etudiants/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerEtudiant(@PathVariable Long id) {
        etudiantService.supprimer(id);
    }

    @GetMapping("/enseignants")
    public List<EnseignantDto> enseignants() {
        return enseignantService.lister().stream().map(mapper::toDto).toList();
    }

    @PostMapping("/enseignants")
    @ResponseStatus(HttpStatus.CREATED)
    public EnseignantDto creerEnseignant(@Valid @RequestBody EnseignantDto dto) {
        return mapper.toDto(enseignantService.creer(dto.getNom(), dto.getPrenom(), dto.getEmail(), dto.getMotDePasse()));
    }

    @PutMapping("/enseignants/{id}")
    public EnseignantDto modifierEnseignant(@PathVariable Long id, @Valid @RequestBody EnseignantDto dto) {
        return mapper.toDto(enseignantService.modifier(id, dto.getNom(), dto.getPrenom(), dto.getEmail(), dto.getMotDePasse()));
    }

    @DeleteMapping("/enseignants/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerEnseignant(@PathVariable Long id) {
        enseignantService.supprimer(id);
    }

    @GetMapping("/entreprises")
    public List<EntrepriseDto> entreprises() {
        return entrepriseService.lister().stream().map(mapper::toDto).toList();
    }

    @PostMapping("/entreprises")
    @ResponseStatus(HttpStatus.CREATED)
    public EntrepriseDto creerEntreprise(@Valid @RequestBody EntrepriseDto dto) {
        return mapper.toDto(entrepriseService.creer(mapper.toEntity(dto)));
    }

    @PutMapping("/entreprises/{id}")
    public EntrepriseDto modifierEntreprise(@PathVariable Long id, @Valid @RequestBody EntrepriseDto dto) {
        return mapper.toDto(entrepriseService.modifier(id, mapper.toEntity(dto)));
    }

    @DeleteMapping("/entreprises/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerEntreprise(@PathVariable Long id) {
        entrepriseService.supprimer(id);
    }

    @PostMapping("/affectation")
    public EtudiantDto affecter(@Valid @RequestBody AffectationDto dto) {
        return mapper.toDto(etudiantService.affecterEnseignant(dto.getEtudiantId(), dto.getEnseignantId()));
    }

    @GetMapping("/stages")
    public List<StageDto> stages() {
        return stageService.lister().stream().map(mapper::toDto).toList();
    }

    @PostMapping("/stages")
    @ResponseStatus(HttpStatus.CREATED)
    public StageDto creerStage(@Valid @RequestBody StageDto dto) {
        return mapper.toDto(stageService.creer(dto.getEtudiantId(), dto.getEntrepriseId(),
                dto.getSujet(), dto.getDateDebut(), dto.getDateFin()));
    }

    @PutMapping("/stages/{id}")
    public StageDto modifierStage(@PathVariable Long id, @Valid @RequestBody StageDto dto) {
        StatutStage statut = dto.getStatut() == null ? StatutStage.EN_ATTENTE : dto.getStatut();
        return mapper.toDto(stageService.modifier(id, dto.getEntrepriseId(), dto.getSujet(),
                dto.getDateDebut(), dto.getDateFin(), statut));
    }

    @DeleteMapping("/stages/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerStage(@PathVariable Long id) {
        stageService.supprimer(id);
    }
}
