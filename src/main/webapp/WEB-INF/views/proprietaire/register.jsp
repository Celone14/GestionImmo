<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Inscription - GestionLocImmeubles</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header bg-primary text-white text-center">
                        <h3>Inscription</h3>
                    </div>

                    <div class="card-body">
                        <!-- Message d'erreur simple -->
                        <% if (request.getAttribute("erreur") != null) { %>
                            <div class="alert alert-danger">
                                <%= request.getAttribute("erreur") %>
                            </div>
                        <% } %>

                        <form method="post" action="${pageContext.request.contextPath}/inscription">

                            <div class="mb-3">
                                <label class="form-label">Nom complet *</label>
                                <input type="text" class="form-control" name="nomComplet"
                                       value="<%= request.getParameter("nomComplet") != null ? request.getParameter("nomComplet") : "" %>"
                                       required>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Email *</label>
                                <input type="email" class="form-control" name="email"
                                       value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>"
                                       required>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Mot de passe *</label>
                                <input type="password" class="form-control" name="motDePasse" required>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Type de compte *</label>
                                <select class="form-select" name="role" required>
                                    <option value="">Choisir...</option>
                                    <option value="LOCATAIRE">Locataire</option>
                                    <option value="PROPRIETAIRE">Propriétaire</option>
                                </select>
                            </div>

                            <div class="d-grid">
                                <button type="submit" class="btn btn-primary">S'inscrire</button>
                            </div>
                        </form>

                        <div class="text-center mt-3">
                            <a href="${pageContext.request.contextPath}/connexion">Déjà un compte ? Se connecter</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>