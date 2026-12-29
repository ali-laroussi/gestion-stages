package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.entity.Enseignant;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Role;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.exception.ResourceNotFoundException;
import tn.iit.stages.repository.EnseignantRepository;
import tn.iit.stages.repository.EtudiantRepository;
import tn.iit.stages.repository.UtilisateurRepository;
import tn.iit.stages.service.EnseignantService;

import java.util.List;

@Service
@Transactional
public class EnseignantServiceImpl implements EnseignantService {

    private final EnseignantRepository enseignantRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final EtudiantRepository etudiantRepository;

    public EnseignantServiceImpl(EnseignantRepository enseignantRepository,
                                 UtilisateurRepository utilisateurRepository,
                                 EtudiantRepository etudiantRepository) {
        this.enseignantRepository = enseignantRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.etudiantRepository = etudiantRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enseignant> lister() {
        return enseignantRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Enseignant trouverParId(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Enseignant trouverParUtilisateurId(Long utilisateurId) {
        return enseignantRepository.findByUtilisateurId(utilisateurId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable pour l'utilisateur " + utilisateurId));
    }

    @Override
    public Enseignant creer(String nom, String prenom, String email, String motDePasse) {
        if (utilisateurRepository.existsByEmail(email)) {
            throw new BusinessException("Cet email est deja utilise.");
        }
        Utilisateur utilisateur = new Utilisateur(nom, prenom, email, motDePasse, Role.ENSEIGNANT);
        return enseignantRepository.save(new Enseignant(utilisateur));
    }

    @Override
    public Enseignant modifier(Long id, String nom, String prenom, String email, String motDePasse) {
        Enseignant enseignant = trouverParId(id);
        Utilisateur utilisateur = enseignant.getUtilisateur();
        if (!utilisateur.getEmail().equals(email) && utilisateurRepository.existsByEmail(email)) {
            throw new BusinessException("Cet email est deja utilise.");
        }
        utilisateur.setNom(nom);
        utilisateur.setPrenom(prenom);
        utilisateur.setEmail(email);
        if (motDePasse != null && !motDePasse.isBlank()) {
            utilisateur.setMotDePasse(motDePasse);
        }
        return enseignantRepository.save(enseignant);
    }

    @Override
    public void supprimer(Long id) {
        Enseignant enseignant = trouverParId(id);
        List<Etudiant> etudiants = etudiantRepository.findByEnseignantId(id);
        if (!etudiants.isEmpty()) {
            throw new BusinessException("Impossible de supprimer un enseignant encore affecte a des etudiants.");
        }
        enseignantRepository.delete(enseignant);
    }
}
