package tn.iit.stages.config;

import jakarta.servlet.http.HttpSession;
import tn.iit.stages.entity.Utilisateur;
import tn.iit.stages.interceptor.AuthInterceptor;

public final class SessionHelper {

    private SessionHelper() {
    }

    public static Utilisateur courant(HttpSession session) {
        return (Utilisateur) session.getAttribute(AuthInterceptor.SESSION_USER);
    }
}
