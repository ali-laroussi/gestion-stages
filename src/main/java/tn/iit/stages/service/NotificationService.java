package tn.iit.stages.service;

import tn.iit.stages.entity.Notification;
import tn.iit.stages.entity.Utilisateur;

import java.util.List;

public interface NotificationService {

    void notifier(Utilisateur destinataire, String message);

    List<Notification> lister(Long utilisateurId);

    long compterNonLues(Long utilisateurId);

    Notification marquerCommeLue(Long notificationId, Long utilisateurId);

    void marquerToutesCommeLues(Long utilisateurId);
}
