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
import tn.iit.stages.repository.StageRepository;
import tn.iit.stages.repository.UtilisateurRepository;
import tn.iit.stages.service.EtudiantService;

import java.util.List;

@Service
@Transactional
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final EnseignantRepository enseignantRepository;
    private final StageRepository stageRepository;

    public EtudiantServiceImpl(EtudiantRepository etudiantRepository,
                               UtilisateurRepository utilisateurRepository,
                               EnseignantRepository enseignantRepository,
                               StageRepository stageRepository) {
        this.etudiantRepository = etudiantRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.enseignantRepository = enseignantRepository;
        this.stageRepository = stageRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Etudiant> lister() {
        return etudiantRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Etudiant trouverParId(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Etudiant introuvable : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Etudiant trouverParUtilisateurId(Long utilisateurId) {
        return etudiantRepository.findByUtilisateurId(utilisateurId)
                .orElseThrow(() -> new ResourceNotFoundException("Etudiant introuvable pour l'utilisateur " + utilisateurId));
    }

    @Override
    public Etudiant creer(String nom, String prenom, String email, String motDePasse, String filiere) {
        if (utilisateurRepository.existsByEmail(email)) {
            throw new BusinessException("Cet email est deja utilise.");
        }
        Utilisateur utilisateur = new Utilisateur(nom, prenom, email, motDePasse, Role.ETUDIANT);
        Etudiant etudiant = new Etudiant(filiere, utilisateur);
        return etudiantRepository.save(etudiant);
    }

    @Override
    public Etudiant modifier(Long id, String nom, String prenom, String email, String motDePasse, String filiere) {
        Etudiant etudiant = trouverParId(id);
        Utilisateur utilisateur = etudiant.getUtilisateur();
        if (!utilisateur.getEmail().equals(email) && utilisateurRepository.existsByEmail(email)) {
            throw new BusinessException("Cet email est deja utilise.");
        }
        utilisateur.setNom(nom);
        utilisateur.setPrenom(prenom);
        utilisateur.setEmail(email);
        if (motDePasse != null && !motDePasse.isBlank()) {
            utilisateur.setMotDePasse(motDePasse);
        }
        etudiant.setFiliere(filiere);
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void supprimer(Long id) {
        Etudiant etudiant = trouverParId(id);
        if (stageRepository.existsByEtudiantId(id)) {
            throw new BusinessException("Impossible de supprimer un etudiant qui a un stage.");
        }
        etudiantRepository.delete(etudiant);
    }

    @Override
    public Etudiant affecterEnseignant(Long etudiantId, Long enseignantId) {
        Etudiant etudiant = trouverParId(etudiantId);
        Enseignant enseignant = enseignantRepository.findById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable : " + enseignantId));
        etudiant.setEnseignant(enseignant);
        return etudiantRepository.save(etudiant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Etudiant> listerParEnseignant(Long enseignantId) {
        return etudiantRepository.findByEnseignantId(enseignantId);
    }
}
