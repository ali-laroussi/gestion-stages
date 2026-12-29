package tn.iit.stages.service;

import tn.iit.stages.entity.Entreprise;

import java.util.List;

public interface EntrepriseService {

    List<Entreprise> lister();

    Entreprise trouverParId(Long id);

    Entreprise creer(Entreprise entreprise);

    Entreprise modifier(Long id, Entreprise entreprise);

    void supprimer(Long id);
}
