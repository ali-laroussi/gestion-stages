package tn.iit.stages.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import tn.iit.stages.entity.Role;
import tn.iit.stages.entity.Utilisateur;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    public static final String SESSION_USER = "utilisateur";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        HttpSession session = request.getSession(false);
        Utilisateur utilisateur = session == null ? null : (Utilisateur) session.getAttribute(SESSION_USER);

        if (utilisateur == null) {
            if (path.startsWith("/api/")) {
                ecrireErreur(response, HttpServletResponse.SC_UNAUTHORIZED, "Authentification requise.");
                return false;
            }
            response.sendRedirect("/login");
            return false;
        }

        Role role = utilisateur.getRole();
        if (estChemin(path, "/admin") || path.startsWith("/api/admin")) {
            return autoriser(role == Role.ADMIN, path, response);
        }
        if (estChemin(path, "/enseignant") || path.startsWith("/api/enseignant")) {
            return autoriser(role == Role.ENSEIGNANT, path, response);
        }
        if (estChemin(path, "/etudiant") || path.startsWith("/api/etudiant")) {
            return autoriser(role == Role.ETUDIANT, path, response);
        }
        if (path.startsWith("/api/notifications") && role == Role.ADMIN) {
            ecrireErreur(response, HttpServletResponse.SC_FORBIDDEN, "Acces refuse.");
            return false;
        }
        return true;
    }

    private boolean estChemin(String path, String prefixe) {
        return path.equals(prefixe) || path.startsWith(prefixe + "/");
    }

    private boolean autoriser(boolean ok, String path, HttpServletResponse response) throws Exception {
        if (ok) {
            return true;
        }
        if (path.startsWith("/api/")) {
            ecrireErreur(response, HttpServletResponse.SC_FORBIDDEN, "Acces refuse.");
            return false;
        }
        response.sendRedirect("/login?erreur=acces");
        return false;
    }

    private void ecrireErreur(HttpServletResponse response, int status, String message) throws Exception {
        response.setStatus(status);
        response.setContentType("application/json");
        response.getWriter().write("{\"status\":" + status + ",\"message\":\"" + message + "\"}");
    }
}
