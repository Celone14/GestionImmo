<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Tableau de Bord - Propriétaire</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
 <!-- Bloc du dashboard principal -->
        <%
            String contentPage = (String) request.getAttribute("contentPage");
            if (contentPage == null || contentPage.equals("/WEB-INF/views/proprietaire/dashboard.jsp")) {
        %>
        <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
            <!-- Accueil -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-home me-2"></i>Accueil</h5>
                        <p class="card-text">Page d'accueil de l'application</p>
                        <a href="${pageContext.request.contextPath}/" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Connexion -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-sign-in-alt me-2"></i>Connexion</h5>
                        <p class="card-text">Accéder à votre compte</p>
                        <a href="${pageContext.request.contextPath}/connexion" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Inscription -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-user-plus me-2"></i>Inscription</h5>
                        <p class="card-text">Créer un nouveau compte</p>
                        <a href="${pageContext.request.contextPath}/page?v=register" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Immeubles -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-building me-2"></i>Immeubles</h5>
                        <p class="card-text">Gérer les immeubles enregistrés</p>
                        <a href="${pageContext.request.contextPath}/page?v=immeubles" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Unités -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-door-open me-2"></i>Unités</h5>
                        <p class="card-text">Consulter les unités disponibles</p>
                        <a href="${pageContext.request.contextPath}/page?v=units" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Locations -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-key me-2"></i>Locations</h5>
                        <p class="card-text">Suivre les contrats de location</p>
                        <a href="${pageContext.request.contextPath}/page?v=locations" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Profil -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-user-circle me-2"></i>Profil</h5>
                        <p class="card-text">Voir ou modifier vos informations</p>
                        <a href="${pageContext.request.contextPath}/page?v=profile" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Mes Locations -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-list me-2"></i>Mes Locations</h5>
                        <p class="card-text">Historique et gestion personnelle</p>
                        <a href="${pageContext.request.contextPath}/page?v=mes-locations" class="btn btn-outline-primary">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Administration -->
            <div class="col">
                <div class="card shadow-sm h-100 border-danger">
                    <div class="card-body">
                        <h5 class="card-title text-danger"><i class="fas fa-cog me-2"></i>Administration</h5>
                        <p class="card-text">Accès réservé aux administrateurs</p>
                        <a href="${pageContext.request.contextPath}/page?v=admin" class="btn btn-outline-danger">Accéder</a>
                    </div>
                </div>
            </div>

            <!-- Déconnexion -->
            <div class="col">
                <div class="card shadow-sm h-100">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-sign-out-alt me-2"></i>Déconnexion</h5>
                        <p class="card-text">Quitter votre session</p>
                        <a href="${pageContext.request.contextPath}/page?v=logout" class="btn btn-outline-secondary">Déconnecter</a>
                    </div>
                </div>
            </div>
        </div>
        <% } %>

        <!-- Inclusion dynamique de la vue ciblée -->
        <%
            if (contentPage != null && contentPage.startsWith("/WEB-INF/views/")) {
        %>
        <section class="mt-5">
            <jsp:include page="<%= contentPage %>" />
        </section>
        <%
            }
        %>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>