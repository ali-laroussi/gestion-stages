package tn.iit.stages.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import tn.iit.stages.entity.Enseignant;
import tn.iit.stages.entity.Etudiant;
import tn.iit.stages.entity.Role;
import tn.iit.stages.entity.Utilisateur;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class EtudiantRepositoryTest {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private EnseignantRepository enseignantRepository;

    @Test
    void doitRetrouverUnEtudiantParEmail() {
        Utilisateur utilisateur = new Utilisateur("Ben Ali", "Amira", "amira@test.tn", "etu123", Role.ETUDIANT);
        etudiantRepository.save(new Etudiant("Informatique", utilisateur));

        assertTrue(etudiantRepository.findByUtilisateurEmail("amira@test.tn").isPresent());
    }

    @Test
    void doitListerLesEtudiantsAffectesAUnEnseignant() {
        Enseignant enseignant = enseignantRepository.save(
                new Enseignant(new Utilisateur("Dupont", "Marie", "marie@test.tn", "ens123", Role.ENSEIGNANT)));

        Etudiant etudiant = new Etudiant("Informatique",
                new Utilisateur("Trabelsi", "Yassine", "yassine@test.tn", "etu123", Role.ETUDIANT));
        etudiant.setEnseignant(enseignant);
        etudiantRepository.save(etudiant);

        List<Etudiant> resultat = etudiantRepository.findByEnseignantId(enseignant.getId());
        assertEquals(1, resultat.size());
        assertEquals("Yassine", resultat.get(0).getUtilisateur().getPrenom());
    }

    @Test
    void doitCompterLesEtudiantsSansEncadrant() {
        etudiantRepository.save(new Etudiant("Reseaux",
                new Utilisateur("Gharbi", "Nour", "nour@test.tn", "etu123", Role.ETUDIANT)));

        assertEquals(1, etudiantRepository.countByEnseignantIsNull());
    }
}
