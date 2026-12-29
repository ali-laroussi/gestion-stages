package tn.iit.stages.service;

import tn.iit.stages.entity.Utilisateur;

public interface AuthService {

    Utilisateur authentifier(String email, String motDePasse);
}
