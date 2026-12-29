package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.repository.UtilisateurRepository;
import tn.iit.stages.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepository utilisateurRepository;

    public AuthServiceImpl(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public Utilisateur authentifier(String email, String motDePasse) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("Email ou mot de passe incorrect."));
        if (!utilisateur.getMotDePasse().equals(motDePasse)) {
            throw new BusinessException("Email ou mot de passe incorrect.");
        }
        return utilisateur;
    }
}
