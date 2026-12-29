package tn.iit.stages.dto;

public class StatistiqueDto {

    private long nbEtudiants;
    private long nbEnseignants;
    private long nbEntreprises;
    private long nbStages;
    private long stagesEnAttente;
    private long stagesEnCours;
    private long stagesTermines;
    private long etudiantsSansEncadrant;
    private long etapesValidees;
    private long etapesEnCours;

    public long getNbEtudiants() {
        return nbEtudiants;
    }

    public void setNbEtudiants(long nbEtudiants) {
        this.nbEtudiants = nbEtudiants;
    }

    public long getNbEnseignants() {
        return nbEnseignants;
    }

    public void setNbEnseignants(long nbEnseignants) {
        this.nbEnseignants = nbEnseignants;
    }

    public long getNbEntreprises() {
        return nbEntreprises;
    }

    public void setNbEntreprises(long nbEntreprises) {
        this.nbEntreprises = nbEntreprises;
    }

    public long getNbStages() {
        return nbStages;
    }

    public void setNbStages(long nbStages) {
        this.nbStages = nbStages;
    }

    public long getStagesEnAttente() {
        return stagesEnAttente;
    }

    public void setStagesEnAttente(long stagesEnAttente) {
        this.stagesEnAttente = stagesEnAttente;
    }

    public long getStagesEnCours() {
        return stagesEnCours;
    }

    public void setStagesEnCours(long stagesEnCours) {
        this.stagesEnCours = stagesEnCours;
    }

    public long getStagesTermines() {
        return stagesTermines;
    }

    public void setStagesTermines(long stagesTermines) {
        this.stagesTermines = stagesTermines;
    }

    public long getEtudiantsSansEncadrant() {
        return etudiantsSansEncadrant;
    }

    public void setEtudiantsSansEncadrant(long etudiantsSansEncadrant) {
        this.etudiantsSansEncadrant = etudiantsSansEncadrant;
    }

    public long getEtapesValidees() {
        return etapesValidees;
    }

    public void setEtapesValidees(long etapesValidees) {
        this.etapesValidees = etapesValidees;
    }

    public long getEtapesEnCours() {
        return etapesEnCours;
    }

    public void setEtapesEnCours(long etapesEnCours) {
        this.etapesEnCours = etapesEnCours;
    }
}
