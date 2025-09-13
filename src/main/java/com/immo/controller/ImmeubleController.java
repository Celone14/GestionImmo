package com.immo.controller;

import com.immo.model.Immeuble;
import com.immo.model.Proprietaire;
import com.immo.model.UniteLocation;
import com.immo.service.ImmeubleService;
import com.immo.service.UniteLocationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/proprietaire/immeubles/*")
public class ImmeubleController extends HttpServlet {
    private final ImmeubleService immeubleService;
    private final UniteLocationService uniteLocationService;

    public ImmeubleController() {
        this.immeubleService = new ImmeubleService();
        this.uniteLocationService = new UniteLocationService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Proprietaire proprietaire = (Proprietaire) session.getAttribute("utilisateur");
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            // Lister tous les immeubles du propriétaire
            List<Immeuble> immeubles = immeubleService.trouverImmeublesParProprietaire(proprietaire);
            request.setAttribute("immeubles", immeubles);
            request.getRequestDispatcher("/WEB-INF/views/proprietaire/immeubles.jsp").forward(request, response);
        }
        else if (pathInfo.startsWith("/ajouter")) {
            // Afficher le formulaire d'ajout
            request.getRequestDispatcher("/WEB-INF/views/proprietaire/ajouterImmeuble.jsp").forward(request, response);
        }
        else if (pathInfo.startsWith("/modifier/")) {
            // Afficher le formulaire de modification
            String[] pathParts = pathInfo.split("/");
            if (pathParts.length >= 3) {
                Long immeubleId = Long.parseLong(pathParts[2]);
                Immeuble immeuble = immeubleService.trouverImmeubleParId(immeubleId);

                if (immeuble != null && immeuble.getProprietaire().getId().equals(proprietaire.getId())) {
                    request.setAttribute("immeuble", immeuble);
                    request.getRequestDispatcher("/WEB-INF/views/proprietaire/modifierImmeuble.jsp").forward(request, response);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Immeuble non trouvé");
                }
            }
        }
        else if (pathInfo.startsWith("/unites/")) {
            // Lister les unités d'un immeuble
            String[] pathParts = pathInfo.split("/");
            if (pathParts.length >= 3) {
                Long immeubleId = Long.parseLong(pathParts[2]);
                Immeuble immeuble = immeubleService.trouverImmeubleParId(immeubleId);

                if (immeuble != null && immeuble.getProprietaire().getId().equals(proprietaire.getId())) {
                    List<UniteLocation> unites = uniteLocationService.trouverUnitesParImmeuble(immeuble);
                    request.setAttribute("immeuble", immeuble);
                    request.setAttribute("unites", unites);
                    request.getRequestDispatcher("/WEB-INF/views/proprietaire/unitesImmeuble.jsp").forward(request, response);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Immeuble non trouvé");
                }
            }
        }
        else {
            // Détails d'un immeuble spécifique
            String[] pathParts = pathInfo.split("/");
            if (pathParts.length >= 2) {
                Long immeubleId = Long.parseLong(pathParts[1]);
                Immeuble immeuble = immeubleService.trouverImmeubleParId(immeubleId);

                if (immeuble != null && immeuble.getProprietaire().getId().equals(proprietaire.getId())) {
                    request.setAttribute("immeuble", immeuble);
                    request.getRequestDispatcher("/WEB-INF/views/proprietaire/detailsImmeuble.jsp").forward(request, response);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Immeuble non trouvé");
                }
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Proprietaire proprietaire = (Proprietaire) session.getAttribute("utilisateur");
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            // Créer un nouvel immeuble
            String nom = request.getParameter("nom");
            String adresse = request.getParameter("adresse");
            String description = request.getParameter("description");
            String nombreUnitesStr = request.getParameter("nombreUnites");

            Immeuble immeuble = new Immeuble();
            immeuble.setNom(nom);
            immeuble.setAdresse(adresse);
            immeuble.setDescription(description);

            if (nombreUnitesStr != null && !nombreUnitesStr.isEmpty()) {
                immeuble.setNombreUnites(Integer.parseInt(nombreUnitesStr));
            }

            immeuble.setProprietaire(proprietaire);

            immeubleService.creerImmeuble(immeuble);

            response.sendRedirect(request.getContextPath() + "/proprietaire/immeubles");
        }
        else if (pathInfo.startsWith("/modifier/")) {
            // Modifier un immeuble existant
            String[] pathParts = pathInfo.split("/");
            if (pathParts.length >= 3) {
                Long immeubleId = Long.parseLong(pathParts[2]);
                Immeuble immeuble = immeubleService.trouverImmeubleParId(immeubleId);

                if (immeuble != null && immeuble.getProprietaire().getId().equals(proprietaire.getId())) {
                    String nom = request.getParameter("nom");
                    String adresse = request.getParameter("adresse");
                    String description = request.getParameter("description");
                    String nombreUnitesStr = request.getParameter("nombreUnites");

                    immeuble.setNom(nom);
                    immeuble.setAdresse(adresse);
                    immeuble.setDescription(description);

                    if (nombreUnitesStr != null && !nombreUnitesStr.isEmpty()) {
                        immeuble.setNombreUnites(Integer.parseInt(nombreUnitesStr));
                    }

                    immeubleService.modifierImmeuble(immeuble);

                    response.sendRedirect(request.getContextPath() + "/proprietaire/immeubles");
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Immeuble non trouvé");
                }
            }
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Proprietaire proprietaire = (Proprietaire) session.getAttribute("utilisateur");
        String pathInfo = request.getPathInfo();

        if (pathInfo != null) {
            String[] pathParts = pathInfo.split("/");
            if (pathParts.length >= 2) {
                Long immeubleId = Long.parseLong(pathParts[1]);
                Immeuble immeuble = immeubleService.trouverImmeubleParId(immeubleId);

                if (immeuble != null && immeuble.getProprietaire().getId().equals(proprietaire.getId())) {
                    immeubleService.supprimerImmeuble(immeubleId);
                    response.setStatus(HttpServletResponse.SC_OK);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Immeuble non trouvé");
                }
            }
        }
    }
}