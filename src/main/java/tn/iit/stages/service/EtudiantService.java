package tn.iit.stages.service;

import tn.iit.stages.entity.Etudiant;

import java.util.List;

public interface EtudiantService {

    List<Etudiant> lister();

    Etudiant trouverParId(Long id);

    Etudiant trouverParUtilisateurId(Long utilisateurId);

    Etudiant creer(String nom, String prenom, String email, String motDePasse, String filiere);

    Etudiant modifier(Long id, String nom, String prenom, String email, String motDePasse, String filiere);

    void supprimer(Long id);

    Etudiant affecterEnseignant(Long etudiantId, Long enseignantId);

    List<Etudiant> listerParEnseignant(Long enseignantId);
}
