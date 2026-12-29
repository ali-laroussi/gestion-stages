package tn.iit.stages.controller.rest;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.iit.stages.config.SessionHelper;
import tn.iit.stages.dto.LoginRequest;
import tn.iit.stages.dto.UtilisateurDto;
import tn.iit.stages.entity.Role;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.interceptor.AuthInterceptor;
import tn.iit.stages.mapper.DtoMapper;
import tn.iit.stages.service.AuthService;
import tn.iit.stages.service.EnseignantService;
import tn.iit.stages.service.EtudiantService;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

    private final AuthService authService;
    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final DtoMapper mapper;

    public AuthRestController(AuthService authService,
                              EtudiantService etudiantService,
                              EnseignantService enseignantService,
                              DtoMapper mapper) {
        this.authService = authService;
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.mapper = mapper;
    }

    @PostMapping("/login")
    public UtilisateurDto login(@Valid @RequestBody LoginRequest request, HttpSession session) {
        Utilisateur utilisateur = authService.authentifier(request.getEmail(), request.getMotDePasse());
        session.setAttribute(AuthInterceptor.SESSION_USER, utilisateur);
        return mapper.toDto(utilisateur, profilId(utilisateur));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public UtilisateurDto me(HttpSession session) {
        Utilisateur utilisateur = SessionHelper.courant(session);
        return mapper.toDto(utilisateur, profilId(utilisateur));
    }

    private Long profilId(Utilisateur utilisateur) {
        if (utilisateur.getRole() == Role.ETUDIANT) {
            return etudiantService.trouverParUtilisateurId(utilisateur.getId()).getId();
        }
        if (utilisateur.getRole() == Role.ENSEIGNANT) {
            return enseignantService.trouverParUtilisateurId(utilisateur.getId()).getId();
        }
        return null;
    }
}
