package tn.iit.stages.controller.rest;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.iit.stages.config.SessionHelper;
import tn.iit.stages.dto.NotificationDto;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.mapper.DtoMapper;
import tn.iit.stages.service.NotificationService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationRestController {

    private final NotificationService notificationService;
    private final DtoMapper mapper;

    public NotificationRestController(NotificationService notificationService, DtoMapper mapper) {
        this.notificationService = notificationService;
        this.mapper = mapper;
    }

    @GetMapping
    public List<NotificationDto> lister(HttpSession session) {
        return notificationService.lister(utilisateur(session).getId())
                .stream().map(mapper::toDto).toList();
    }

    @GetMapping("/non-lues")
    public Map<String, Long> compterNonLues(HttpSession session) {
        return Map.of("nombre", notificationService.compterNonLues(utilisateur(session).getId()));
    }

    @PutMapping("/{id}/lire")
    public NotificationDto marquerCommeLue(@PathVariable Long id, HttpSession session) {
        return mapper.toDto(notificationService.marquerCommeLue(id, utilisateur(session).getId()));
    }

    @PutMapping("/lire-tout")
    public void marquerToutesCommeLues(HttpSession session) {
        notificationService.marquerToutesCommeLues(utilisateur(session).getId());
    }

    private Utilisateur utilisateur(HttpSession session) {
        return SessionHelper.courant(session);
    }
}
