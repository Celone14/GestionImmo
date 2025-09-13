package com.immo.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/proprietaire/*")
public class ProprietaireFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialisation du filtre
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        String cheminConnexion = httpRequest.getContextPath() + "/connexion";
        String uri = httpRequest.getRequestURI();

        // Autoriser l'accès aux ressources statiques (CSS, JS, images)
        if (uri.startsWith(httpRequest.getContextPath() + "/css/") ||
                uri.startsWith(httpRequest.getContextPath() + "/js/") ||
                uri.startsWith(httpRequest.getContextPath() + "/images/")) {
            chain.doFilter(request, response);
            return;
        }

        // Vérifier si l'utilisateur est connecté
        if (session == null || session.getAttribute("utilisateur") == null) {
            // Stocker l'URL demandée pour redirection après connexion
            if (httpRequest.getMethod().equalsIgnoreCase("GET")) {
                session.setAttribute("redirectAfterLogin", uri);
            }
            httpResponse.sendRedirect(cheminConnexion);
            return;
        }

        // Vérifier le rôle de l'utilisateur
        String role = (String) session.getAttribute("role");
        if (!"PROPRIETAIRE".equals(role)) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Accès refusé. Vous devez être propriétaire pour accéder à cette page.");
            return;
        }

        // Vérifier que l'utilisateur accède seulement à ses propres ressources
        if (uri.contains("/proprietaire/immeubles/")) {
            String[] pathParts = uri.split("/");
            if (pathParts.length > 0) {
                try {
                    Long userId = (Long) session.getAttribute("userId");
                    String lastPart = pathParts[pathParts.length - 1];

                    // Si c'est une requête pour un immeuble spécifique, vérifier que le propriétaire est bien le propriétaire de l'immeuble
                    if (!lastPart.equals("immeubles") && !lastPart.isEmpty()) {
                        // Cette vérification sera faite dans le contrôleur pour plus de sécurité
                    }
                } catch (NumberFormatException e) {
                    // Ce n'est pas un ID, on continue
                }
            }
        }

        // Ajouter des en-têtes de sécurité
        httpResponse.setHeader("X-Frame-Options", "DENY");
        httpResponse.setHeader("X-Content-Type-Options", "nosniff");
        httpResponse.setHeader("X-XSS-Protection", "1; mode=block");

        // Continuer la chaine de filtres
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Nettoyage du filtre
    }

    // Méthode utilitaire pour extraire l'ID de l'URL
    private Long extractIdFromUrl(String url) {
        try {
            String[] parts = url.split("/");
            String lastPart = parts[parts.length - 1];
            return Long.parseLong(lastPart);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}