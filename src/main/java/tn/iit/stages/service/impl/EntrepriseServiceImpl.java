package tn.iit.stages.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.stages.entity.Entreprise;
import tn.iit.stages.exception.BusinessException;
import tn.iit.stages.exception.ResourceNotFoundException;
import tn.iit.stages.repository.EntrepriseRepository;
import tn.iit.stages.repository.StageRepository;
import tn.iit.stages.service.EntrepriseService;

import java.util.List;

@Service
@Transactional
public class EntrepriseServiceImpl implements EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;
    private final StageRepository stageRepository;

    public EntrepriseServiceImpl(EntrepriseRepository entrepriseRepository, StageRepository stageRepository) {
        this.entrepriseRepository = entrepriseRepository;
        this.stageRepository = stageRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Entreprise> lister() {
        return entrepriseRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Entreprise trouverParId(Long id) {
        return entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise introuvable : " + id));
    }

    @Override
    public Entreprise creer(Entreprise entreprise) {
        entreprise.setId(null);
        return entrepriseRepository.save(entreprise);
    }

    @Override
    public Entreprise modifier(Long id, Entreprise donnees) {
        Entreprise entreprise = trouverParId(id);
        entreprise.setNom(donnees.getNom());
        entreprise.setAdresse(donnees.getAdresse());
        entreprise.setEmail(donnees.getEmail());
        entreprise.setTelephone(donnees.getTelephone());
        entreprise.setSecteur(donnees.getSecteur());
        return entrepriseRepository.save(entreprise);
    }

    @Override
    public void supprimer(Long id) {
        Entreprise entreprise = trouverParId(id);
        if (stageRepository.existsByEntrepriseId(id)) {
            throw new BusinessException("Impossible de supprimer une entreprise liee a un stage.");
        }
        entrepriseRepository.delete(entreprise);
    }
}
