<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion - GestionLocImmeubles</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- Bootstrap & FontAwesome -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        body {
            background-color: #f5faff;
        }
        .card {
            border-radius: 12px;
        }
        .form-control:focus {
            border-color: #0d6efd;
            box-shadow: 0 0 0 0.2rem rgba(13, 110, 253, 0.25);
        }
        .demo-box {
            background-color: #f8f9fa;
            border: 1px solid #dee2e6;
            padding: 1rem;
            border-radius: 8px;
        }
    </style>
</head>
<body>
<div class="container py-5">
    <h1 class="text-center mb-5 text-primary">
        <i class="fas fa-building me-2"></i>GestionLocImmeubles
    </h1>

    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card shadow">
                <div class="card-header text-center bg-primary text-white py-3">
                    <h3 class="mb-0">
                        <i class="fas fa-sign-in-alt me-2"></i>Connexion
                    </h3>
                    <small class="opacity-75">Accédez à votre espace de gestion</small>
                </div>
                <div class="card-body p-4">
                    <form method="post" action="${pageContext.request.contextPath}/connexion">
                        <div class="mb-3">
                            <label for="email" class="form-label fw-bold">
                                <i class="fas fa-envelope me-2 text-primary"></i>Adresse email
                            </label>
                            <input type="email" class="form-control form-control-lg" id="email" name="email" required
                                   placeholder="votre.email@exemple.com">
                        </div>

                        <div class="mb-3">
                            <label for="password" class="form-label fw-bold">
                                <i class="fas fa-lock me-2 text-primary"></i>Mot de passe
                            </label>
                            <input type="password" class="form-control form-control-lg" id="password" name="password" required
                                   placeholder="Votre mot de passe">
                        </div>

                        <div class="mb-4">
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" id="rememberMe" name="rememberMe">
                                <label class="form-check-label" for="rememberMe">
                                    Se souvenir de moi
                                </label>
                            </div>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary btn-lg">
                                <i class="fas fa-sign-in-alt me-2"></i>Se Connecter
                            </button>
                        </div>
                    </form>

                    <div class="text-center mt-4">
                        <a href="#" class="text-decoration-none">
                            <i class="fas fa-question-circle me-1"></i>Mot de passe oublié ?
                        </a>
                    </div>
                </div>

                <div class="card-footer text-center bg-light py-3">
                    <span class="text-muted">Pas encore de compte ?</span>
                    <a href="${pageContext.request.contextPath}/page?v=register" class="text-decoration-none fw-bold">
                        S'inscrire maintenant
                    </a>
                </div>
            </div>
            <!-- Retour au dashboard -->
            <div class="text-center mt-4">
                <a href="${pageContext.request.contextPath}/" class="btn btn-outline-secondary">
                    <i class="fas fa-home me-1"></i>Retour au Dashboard
                </a>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
