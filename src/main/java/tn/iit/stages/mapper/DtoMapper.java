package tn.iit.stages.mapper;

import org.springframework.stereotype.Component;
import tn.iit.stages.dto.AvancementDto;
import tn.iit.stages.dto.EnseignantDto;
import tn.iit.stages.dto.EntrepriseDto;
import tn.iit.stages.dto.EtapeDto;
import tn.iit.stages.dto.EtudiantDto;
import tn.iit.stages.dto.LivrableDto;
import tn.iit.stages.dto.NotificationDto;
import tn.iit.stages.dto.ObservationDto;
import tn.iit.stages.dto.ReunionDto;
import tn.iit.stages.dto.StageDto;
import tn.iit.stages.dto.UtilisateurDto;
import tn.iit.stages.entity.Avancement;
import tn.iit.stages.entity.Enseignant;
import tn.iit.stages.entity.Entreprise;
import tn.iit.stages.entity.EtapeSuivi;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Livrable;
import tn.iit.stages.entity.Notification;
import tn.iit.stages.entity.Observation;
import tn.iit.stages.entity.Reunion;
import tn.iit.stages.entity.Stage;
import tn.iit.stages.entity.Utilisateur;

@Component
public class DtoMapper {

    public UtilisateurDto toDto(Utilisateur utilisateur, Long profilId) {
        UtilisateurDto dto = new UtilisateurDto();
        dto.setId(utilisateur.getId());
        dto.setNom(utilisateur.getNom());
        dto.setPrenom(utilisateur.getPrenom());
        dto.setEmail(utilisateur.getEmail());
        dto.setRole(utilisateur.getRole());
        dto.setProfilId(profilId);
        return dto;
    }

    public EtudiantDto toDto(Etudiant etudiant) {
        EtudiantDto dto = new EtudiantDto();
        dto.setId(etudiant.getId());
        dto.setNom(etudiant.getUtilisateur().getNom());
        dto.setPrenom(etudiant.getUtilisateur().getPrenom());
        dto.setEmail(etudiant.getUtilisateur().getEmail());
        dto.setFiliere(etudiant.getFiliere());
        if (etudiant.getEnseignant() != null) {
            dto.setEnseignantId(etudiant.getEnseignant().getId());
            dto.setEnseignantNom(etudiant.getEnseignant().getUtilisateur().getNomComplet());
        }
        if (etudiant.getStage() != null) {
            dto.setStageId(etudiant.getStage().getId());
        }
        return dto;
    }

    public EnseignantDto toDto(Enseignant enseignant) {
        EnseignantDto dto = new EnseignantDto();
        dto.setId(enseignant.getId());
        dto.setNom(enseignant.getUtilisateur().getNom());
        dto.setPrenom(enseignant.getUtilisateur().getPrenom());
        dto.setEmail(enseignant.getUtilisateur().getEmail());
        dto.setNbEtudiants(enseignant.getEtudiants() == null ? 0 : enseignant.getEtudiants().size());
        return dto;
    }

    public EntrepriseDto toDto(Entreprise entreprise) {
        EntrepriseDto dto = new EntrepriseDto();
        dto.setId(entreprise.getId());
        dto.setNom(entreprise.getNom());
        dto.setAdresse(entreprise.getAdresse());
        dto.setEmail(entreprise.getEmail());
        dto.setTelephone(entreprise.getTelephone());
        dto.setSecteur(entreprise.getSecteur());
        return dto;
    }

    public Entreprise toEntity(EntrepriseDto dto) {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());
        entreprise.setEmail(dto.getEmail());
        entreprise.setTelephone(dto.getTelephone());
        entreprise.setSecteur(dto.getSecteur());
        return entreprise;
    }

    public StageDto toDto(Stage stage) {
        StageDto dto = new StageDto();
        dto.setId(stage.getId());
        dto.setSujet(stage.getSujet());
        dto.setDateDebut(stage.getDateDebut());
        dto.setDateFin(stage.getDateFin());
        dto.setStatut(stage.getStatut());
        dto.setEtudiantId(stage.getEtudiant().getId());
        dto.setEtudiantNom(stage.getEtudiant().getUtilisateur().getNomComplet());
        dto.setEntrepriseId(stage.getEntreprise().getId());
        dto.setEntrepriseNom(stage.getEntreprise().getNom());
        return dto;
    }

    public ReunionDto toDto(Reunion reunion) {
        ReunionDto dto = new ReunionDto();
        dto.setId(reunion.getId());
        dto.setDateHeure(reunion.getDateHeure());
        dto.setSujet(reunion.getSujet());
        dto.setCompteRendu(reunion.getCompteRendu());
        dto.setEtudiantId(reunion.getEtudiant().getId());
        dto.setEtudiantNom(reunion.getEtudiant().getUtilisateur().getNomComplet());
        return dto;
    }

    public ObservationDto toDto(Observation observation) {
        ObservationDto dto = new ObservationDto();
        dto.setId(observation.getId());
        dto.setDate(observation.getDate());
        dto.setContenu(observation.getContenu());
        dto.setRecommandation(observation.getRecommandation());
        dto.setEtudiantId(observation.getEtudiant().getId());
        dto.setEtudiantNom(observation.getEtudiant().getUtilisateur().getNomComplet());
        dto.setEnseignantNom(observation.getEnseignant().getUtilisateur().getNomComplet());
        return dto;
    }

    public EtapeDto toDto(EtapeSuivi etape) {
        EtapeDto dto = new EtapeDto();
        dto.setId(etape.getId());
        dto.setTitre(etape.getTitre());
        dto.setDescription(etape.getDescription());
        dto.setOrdre(etape.getOrdre());
        dto.setStatut(etape.getStatut());
        dto.setStageId(etape.getStage().getId());
        return dto;
    }

    public AvancementDto toDto(Avancement avancement) {
        AvancementDto dto = new AvancementDto();
        dto.setId(avancement.getId());
        dto.setDate(avancement.getDate());
        dto.setDescription(avancement.getDescription());
        dto.setPourcentage(avancement.getPourcentage());
        return dto;
    }

    public LivrableDto toDto(Livrable livrable) {
        LivrableDto dto = new LivrableDto();
        dto.setId(livrable.getId());
        dto.setTitre(livrable.getTitre());
        dto.setLien(livrable.getLien());
        dto.setDescription(livrable.getDescription());
        dto.setDateDepot(livrable.getDateDepot());
        return dto;
    }

    public NotificationDto toDto(Notification notification) {
        NotificationDto dto = new NotificationDto();
        dto.setId(notification.getId());
        dto.setMessage(notification.getMessage());
        dto.setDateCreation(notification.getDateCreation());
        dto.setLu(notification.isLu());
        return dto;
    }
}
