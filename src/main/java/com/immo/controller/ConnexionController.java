package com.immo.controller;

import com.immo.model.Utilisateur;
import com.immo.model.RoleUtilisateur;
import com.immo.service.UtilisateurService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/connexion")
public class ConnexionController extends HttpServlet {
    private final UtilisateurService utilisateurService;

    public ConnexionController() {
        this.utilisateurService = new UtilisateurService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Vérifier si l'utilisateur est déjà connecté
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("utilisateur") != null) {
            // Rediriger vers le dashboard approprié selon le rôle
            redirectByRole((Utilisateur) session.getAttribute("utilisateur"), request, response);
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/connexion.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        if (utilisateurService.authentifier(email, motDePasse)) {
            Utilisateur utilisateur = utilisateurService.trouverUtilisateurParEmail(email).get();

            HttpSession session = request.getSession();
            session.setAttribute("utilisateur", utilisateur);
            session.setAttribute("role", utilisateur.getRole().name());
            session.setAttribute("userId", utilisateur.getId());

            // Redirection selon le rôle
            redirectByRole(utilisateur, request, response);
        } else {
            request.setAttribute("erreur", "Email ou mot de passe incorrect");
            request.getRequestDispatcher("/WEB-INF/views/connexion.jsp").forward(request, response);
        }
    }

    private void redirectByRole(Utilisateur utilisateur, HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        switch (utilisateur.getRole()) {
            case ADMIN:
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                break;
            case PROPRIETAIRE:
                response.sendRedirect(request.getContextPath() + "/proprietaire/dashboard");
                break;
            case LOCATAIRE:
                response.sendRedirect(request.getContextPath() + "/locataire/dashboard");
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/");
        }
    }
}