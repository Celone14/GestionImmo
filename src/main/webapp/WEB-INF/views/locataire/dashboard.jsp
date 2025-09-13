<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<h2>Bienvenue dans votre espace locataire</h2>
<div class="row row-cols-1 row-cols-md-2 g-4 mt-4">
    <div class="col">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">🔍 Offres disponibles</h5>
                <p class="card-text">Consultez les unités en location</p>
                <a href="${pageContext.request.contextPath}/page?v=offres" class="btn btn-outline-primary">Voir les offres</a>
            </div>
        </div>
    </div>
    <div class="col">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">📨 Demande de location</h5>
                <p class="card-text">Envoyez une demande pour une unité</p>
                <a href="${pageContext.request.contextPath}/page?v=demande" class="btn btn-outline-primary">Faire une demande</a>
            </div>
        </div>
    </div>
    <div class="col">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">📄 Mes contrats</h5>
                <p class="card-text">Suivez vos contrats de location</p>
                <a href="${pageContext.request.contextPath}/page?v=mes-contrats" class="btn btn-outline-primary">Voir mes contrats</a>
            </div>
        </div>
    </div>
    <div class="col">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">💳 Paiements</h5>
                <p class="card-text">Historique et statut de vos paiements</p>
                <a href="${pageContext.request.contextPath}/page?v=paiements" class="btn btn-outline-primary">Voir mes paiements</a>
            </div>
        </div>
    </div>
    <div class="col">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">👤 Mon profil</h5>
                <p class="card-text">Modifier vos informations personnelles</p>
                <a href="${pageContext.request.contextPath}/page?v=profil" class="btn btn-outline-secondary">Modifier mon profil</a>
            </div>
        </div>
    </div>
</div>