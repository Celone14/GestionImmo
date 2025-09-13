package com.immo.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/inscription")
public class InscriptionController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Afficher simplement le formulaire
        request.getRequestDispatcher("/WEB-INF/views/proprietaire/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String nomComplet = request.getParameter("nomComplet");
            String email = request.getParameter("email");
            String motDePasse = request.getParameter("motDePasse");
            String role = request.getParameter("role");

            // Validation très basique
            if (nomComplet == null || nomComplet.trim().isEmpty()) {
                throw new Exception("Le nom complet est obligatoire");
            }

            if (email == null || email.trim().isEmpty()) {
                throw new Exception("L'email est obligatoire");
            }

            if (motDePasse == null || motDePasse.length() < 3) {
                throw new Exception("Le mot de passe est trop court");
            }

            if (role == null || role.isEmpty()) {
                throw new Exception("Veuillez choisir un type de compte");
            }

            // SIMULATION : Enregistrement fictif
            System.out.println("Nouvel utilisateur:");
            System.out.println("Nom: " + nomComplet);
            System.out.println("Email: " + email);
            System.out.println("Rôle: " + role);
            System.out.println("Mot de passe: " + motDePasse);

            // Redirection vers la connexion avec message de succès
            response.sendRedirect(request.getContextPath() + "/connexion?success=Inscription réussie !");

        } catch (Exception e) {
            // En cas d'erreur, réafficher le formulaire avec le message d'erreur
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("nomComplet", request.getParameter("nomComplet"));
            request.setAttribute("email", request.getParameter("email"));
            request.setAttribute("role", request.getParameter("role"));
            request.getRequestDispatcher("/WEB-INF/views/proprietaire/register.jsp").forward(request, response);
        }
    }
}