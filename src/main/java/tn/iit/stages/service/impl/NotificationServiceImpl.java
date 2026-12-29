package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.entity.Notification;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.exception.ResourceNotFoundException;
import tn.iit.stages.repository.NotificationRepository;
import tn.iit.stages.service.NotificationService;

import java.util.List;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void notifier(Utilisateur destinataire, String message) {
        if (destinataire == null) {
            return;
        }
        notificationRepository.save(new Notification(message, destinataire));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Notification> lister(Long utilisateurId) {
        return notificationRepository.findByDestinataireIdOrderByDateCreationDesc(utilisateurId);
    }

    @Override
    @Transactional(readOnly = true)
    public long compterNonLues(Long utilisateurId) {
        return notificationRepository.countByDestinataireIdAndLuFalse(utilisateurId);
    }

    @Override
    public Notification marquerCommeLue(Long notificationId, Long utilisateurId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification introuvable : " + notificationId));
        if (!notification.getDestinataire().getId().equals(utilisateurId)) {
            throw new BusinessException("Cette notification ne vous appartient pas.");
        }
        notification.setLu(true);
        return notificationRepository.save(notification);
    }

    @Override
    public void marquerToutesCommeLues(Long utilisateurId) {
        List<Notification> notifications = notificationRepository.findByDestinataireIdOrderByDateCreationDesc(utilisateurId);
        for (Notification notification : notifications) {
            notification.setLu(true);
        }
        notificationRepository.saveAll(notifications);
    }
}
