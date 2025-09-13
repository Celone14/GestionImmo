package com.immo.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/page")
public class PageController extends HttpServlet {

    private static final List<String> VUES_AUTORISEES = Arrays.asList(
            "dashboard", "locations", "units", "immeubles", "profile",
            "mes-locations", "admin", "register", "connexion", "logout"
    );

    private static final List<String> VUES_GLOBALES = Arrays.asList(
            "connexion", "register", "logout"
    );

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String vue = request.getParameter("v");

        if (vue == null || vue.isEmpty()) {
            vue = "connexion"; // page par défaut
        }

        if (!VUES_AUTORISEES.contains(vue)) {
            System.err.println("Vue non autorisée demandée: " + vue);
            vue = "connexion";
        }

        String chemin;
        if (VUES_GLOBALES.contains(vue)) {
            chemin = "/WEB-INF/views/" + vue + ".jsp";
        } else {
            chemin = "/WEB-INF/views/proprietaire/" + vue + ".jsp";
        }

        request.setAttribute("contentPage", chemin);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
