package tn.iit.stages.dto;

import jakarta.validation.constraints.NotNull;

public class AffectationDto {

    @NotNull
    private Long etudiantId;

    @NotNull
    private Long enseignantId;

    public Long getEtudiantId() {
        return etudiantId;
    }

    public void setEtudiantId(Long etudiantId) {
        this.etudiantId = etudiantId;
    }

    public Long getEnseignantId() {
        return enseignantId;
    }

    public void setEnseignantId(Long enseignantId) {
        this.enseignantId = enseignantId;
    }
}
