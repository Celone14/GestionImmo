<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card text-center">
            <div class="card-body">
                <i class="fas fa-sign-out-alt fa-4x text-success mb-4"></i>
                <h2>Déconnexion Réussie</h2>
                <p class="text-muted mb-4">Vous avez été déconnecté avec succès de votre compte.</p>

                <div class="alert alert-info" role="alert">
                    <i class="fas fa-info-circle me-2"></i>
                    <strong>Sécurité :</strong> Pour votre sécurité, fermez complètement votre navigateur si vous utilisez un ordinateur partagé.
                </div>

                <div class="d-grid gap-2 d-md-block">
                    <a href="${pageContext.request.contextPath}/" class="btn btn-primary">
                        <i class="fas fa-home me-1"></i>Retour à l'Accueil
                    </a>
                    <a href="${pageContext.request.contextPath}/connexion" class="btn btn-outline-primary">
                        <i class="fas fa-sign-in-alt me-1"></i>Se Reconnecter
                    </a>
                </div>
            </div>
        </div>

        <!-- Statistiques/Info supplémentaires -->
        <div class="card mt-4">
            <div class="card-body">
                <h6 class="card-title">
                    <i class="fas fa-chart-line me-2"></i>Votre Session
                </h6>
                <div class="row text-center">
                    <div class="col-4">
                        <small class="text-muted">Durée</small><br>
                        <strong>45 min</strong>
                    </div>
                    <div class="col-4">
                        <small class="text-muted">Pages visitées</small><br>
                        <strong>12</strong>
                    </div>
                    <div class="col-4">
                        <small class="text-muted">Dernière activité</small><br>
                        <strong>14:32</strong>
                    </div>
                </div>
            </div>
        </div>

        <!-- Liens rapides -->
        <div class="text-center mt-4">
            <h6>Liens Utiles</h6>
            <div class="btn-group" role="group">
                <a href="#" class="btn btn-outline-secondary btn-sm">
                    <i class="fas fa-question-circle me-1"></i>Aide
                </a>
                <a href="#" class="btn btn-outline-secondary btn-sm">
                    <i class="fas fa-envelope me-1"></i>Contact
                </a>
                <a href="#" class="btn btn-outline-secondary btn-sm">
                    <i class="fas fa-shield-alt me-1"></i>Sécurité
                </a>
            </div>
        </div>
    </div>
</div>

<script>
// Auto-redirection après 30 secondes (optionnel)
setTimeout(function() {
    const redirectInfo = document.createElement('div');
    redirectInfo.className = 'alert alert-info mt-3';
    redirectInfo.innerHTML = '<i class="fas fa-clock me-2"></i>Redirection automatique dans 10 secondes...';
    document.querySelector('.col-md-6').appendChild(redirectInfo);

    setTimeout(function() {
        window.location.href = '${pageContext.request.contextPath}/';
    }, 10000);
}, 30000);
</script>