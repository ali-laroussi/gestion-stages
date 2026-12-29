package tn.iit.stages.service;

import tn.iit.stages.entity.Enseignant;

import java.util.List;

public interface EnseignantService {

    List<Enseignant> lister();

    Enseignant trouverParId(Long id);

    Enseignant trouverParUtilisateurId(Long utilisateurId);

    Enseignant creer(String nom, String prenom, String email, String motDePasse);

    Enseignant modifier(Long id, String nom, String prenom, String email, String motDePasse);

    void supprimer(Long id);
}
