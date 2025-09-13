<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h2>Profil Utilisateur</h2>
<p>Modifier vos informations personnelles et préférences.</p>

<div class="row">
    <div class="col-md-8">
        <!-- Informations personnelles -->
        <div class="card mb-4">
            <div class="card-header">
                <h5 class="mb-0">
                    <i class="fas fa-user me-2"></i>Informations Personnelles
                </h5>
            </div>
            <div class="card-body">
                <form>
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="prenom" class="form-label">Prénom</label>
                            <input type="text" class="form-control" id="prenom" name="prenom" value="Jean">
                        </div>
                        <div class="col-md-6 mb-3">
                            <label for="nom" class="form-label">Nom</label>
                            <input type="text" class="form-control" id="nom" name="nom" value="Propriétaire">
                        </div>
                    </div>
                    <div class="mb-3">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" class="form-control" id="email" name="email" value="jean.proprietaire@email.com">
                    </div>
                    <div class="mb-3">
                        <label for="telephone" class="form-label">Téléphone</label>
                        <input type="tel" class="form-control" id="telephone" name="telephone" value="01 23 45 67 89">
                    </div>
                    <div class="mb-3">
                        <label for="adresse" class="form-label">Adresse</label>
                        <textarea class="form-control" id="adresse" name="adresse" rows="2">123 Rue de la République, 75011 Paris</textarea>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        <i class="fas fa-save me-1"></i>Mettre à Jour
                    </button>
                </form>
            </div>
        </div>

        <!-- Changement de mot de passe -->
        <div class="card mb-4">
            <div class="card-header">
                <h5 class="mb-0">
                    <i class="fas fa-lock me-2"></i>Sécurité
                </h5>
            </div>
            <div class="card-body">
                <form>
                    <div class="mb-3">
                        <label for="motDePasseActuel" class="form-label">Mot de passe actuel</label>
                        <input type="password" class="form-control" id="motDePasseActuel" name="motDePasseActuel">
                    </div>
                    <div class="mb-3">
                        <label for="nouveauMotDePasse" class="form-label">Nouveau mot de passe</label>
                        <input type="password" class="form-control" id="nouveauMotDePasse" name="nouveauMotDePasse">
                    </div>
                    <div class="mb-3">
                        <label for="confirmerMotDePasse" class="form-label">Confirmer le nouveau mot de passe</label>
                        <input type="password" class="form-control" id="confirmerMotDePasse" name="confirmerMotDePasse">
                    </div>
                    <button type="submit" class="btn btn-warning">
                        <i class="fas fa-key me-1"></i>Changer le Mot de Passe
                    </button>
                </form>
            </div>
        </div>
    </div>

    <div class="col-md-4">
        <!-- Photo de profil -->
        <div class="card mb-4">
            <div class="card-header">
                <h5 class="mb-0">
                    <i class="fas fa-camera me-2"></i>Photo de Profil
                </h5>
            </div>
            <div class="card-body text-center">
                <div class="avatar bg-primary text-white rounded-circle mx-auto mb-3 d-flex align-items-center justify-content-center" style="width: 80px; height: 80px; font-size: 2rem;">
                    JP
                </div>
                <button class="btn btn-outline-primary btn-sm">
                    <i class="fas fa-upload me-1"></i>Changer la Photo
                </button>
            </div>
        </div>

        <!-- Préférences -->
        <div class="card">
            <div class="card-header">
                <h5 class="mb-0">
                    <i class="fas fa-cog me-2"></i>Préférences
                </h5>
            </div>
            <div class="card-body">
                <div class="form-check mb-2">
                    <input class="form-check-input" type="checkbox" id="notificationEmail" checked>
                    <label class="form-check-label" for="notificationEmail">
                        Notifications par email
                    </label>
                </div>
                <div class="form-check mb-2">
                    <input class="form-check-input" type="checkbox" id="notificationSms">
                    <label class="form-check-label" for="notificationSms">
                        Notifications par SMS
                    </label>
                </div>
                <div class="form-check mb-3">
                    <input class="form-check-input" type="checkbox" id="rappelPaiement" checked>
                    <label class="form-check-label" for="rappelPaiement">
                        Rappels de paiement
                    </label>
                </div>
                <button class="btn btn-outline-secondary btn-sm">
                    <i class="fas fa-save me-1"></i>Sauvegarder
                </button>
            </div>
        </div>
    </div>
</div>