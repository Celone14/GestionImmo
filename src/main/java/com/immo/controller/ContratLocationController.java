package com.immo.controller;

import com.immo.dao.ContratLocationDAO;
import com.immo.model.ContratLocation;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/proprietaire/locations")
public class ContratLocationController extends HttpServlet {
    private ContratLocationDAO dao;

    @Override
    public void init() {
        dao = new ContratLocationDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Charger les données des contrats
            List<ContratLocation> contrats = dao.findAll();
            request.setAttribute("contrats", contrats);

            // Utiliser la même structure que les autres pages
            String chemin = "/WEB-INF/views/proprietaire/locations.jsp";
            request.setAttribute("contentPage", chemin);
            request.getRequestDispatcher("/index.jsp").forward(request, response);

        } catch (Exception e) {
            // Log de l'erreur
            e.printStackTrace();

            // Redirection vers une page d'erreur ou affichage d'un message
            request.setAttribute("errorMessage", "Erreur lors du chargement des contrats: " + e.getMessage());
            request.setAttribute("contentPage", "/WEB-INF/views/proprietaire/error.jsp");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }
}