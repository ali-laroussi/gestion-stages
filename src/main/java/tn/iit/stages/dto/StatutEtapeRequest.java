package tn.iit.stages.dto;

import jakarta.validation.constraints.NotNull;
import tn.iit.stages.entity.StatutEtape;

public class StatutEtapeRequest {

    @NotNull
    private StatutEtape statut;

    public StatutEtape getStatut() {
        return statut;
    }

    public void setStatut(StatutEtape statut) {
        this.statut = statut;
    }
}
