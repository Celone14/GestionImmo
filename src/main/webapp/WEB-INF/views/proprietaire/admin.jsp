<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h2>Administration</h2>
<p>Gestion des utilisateurs, rapports et paramètres système.</p>

<div class="alert alert-warning" role="alert">
    <i class="fas fa-shield-alt me-2"></i>
    <strong>Accès Administrateur</strong> - Cette section est réservée aux administrateurs du système.
</div>

<!-- Menu d'administration -->
<div class="row mb-4">
    <div class="col-md-4">
        <div class="card h-100">
            <div class="card-body text-center">
                <i class="fas fa-users fa-3x text-primary mb-3"></i>
                <h5 class="card-title">Gestion des Utilisateurs</h5>
                <p class="card-text">Ajouter, modifier et supprimer les comptes utilisateurs.</p>
                <button class="btn btn-primary" onclick="loadAdminSection('users')">
                    <i class="fas fa-cog me-1"></i>Gérer
                </button>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100">
            <div class="card-body text-center">
                <i class="fas fa-chart-bar fa-3x text-success mb-3"></i>
                <h5 class="card-title">Rapports</h5>
                <p class="card-text">Consulter les statistiques et générer des rapports.</p>
                <button class="btn btn-success" onclick="loadAdminSection('reports')">
                    <i class="fas fa-chart-line me-1"></i>Voir
                </button>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100">
            <div class="card-body text-center">
                <i class="fas fa-cogs fa-3x text-warning mb-3"></i>
                <h5 class="card-title">Configuration</h5>
                <p class="card-text">Paramètres système et configuration générale.</p>
                <button class="btn btn-warning" onclick="loadAdminSection('config')">
                    <i class="fas fa-wrench me-1"></i>Configurer
                </button>
            </div>
        </div>
    </div>
</div>

<!-- Section de contenu dynamique -->
<div id="adminContent" class="mt-4">
    <!-- Statistiques générales par défaut -->
    <div class="row">
        <div class="col-md-3">
            <div class="card text-center bg-primary text-white">
                <div class="card-body">
                    <h5 class="card-title">45</h5>
                    <p class="card-text">Utilisateurs Actifs</p>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card text-center bg-success text-white">
                <div class="card-body">
                    <h5 class="card-title">128</h5>
                    <p class="card-text">Contrats Total</p>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card text-center bg-warning text-white">
                <div class="card-body">
                    <h5 class="card-title">89</h5>
                    <p class="card-text">Unités Occupées</p>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card text-center bg-info text-white">
                <div class="card-body">
                    <h5 class="card-title">€25,680</h5>
                    <p class="card-text">Revenus Mensuels</p>
                </div>
            </div>
        </div>
    </div>

    <!-- Activité récente -->
    <div class="card mt-4">
        <div class="card-header">
            <h5 class="mb-0">
                <i class="fas fa-clock me-2"></i>Activité Récente du Système
            </h5>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>Date/Heure</th>
                            <th>Utilisateur</th>
                            <th>Action</th>
                            <th>Détails</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>13/09/2025 14:30</td>
                            <td>jean.proprietaire@email.com</td>
                            <td><span class="badge bg-success">Connexion</span></td>
                            <td>Connexion réussie</td>
                        </tr>
                        <tr>
                            <td>13/09/2025 12:15</td>
                            <td>marie.locataire@email.com</td>
                            <td><span class="badge bg-info">Paiement</span></td>
                            <td>Paiement loyer - 380€</td>
                        </tr>
                        <tr>
                            <td>13/09/2025 09:45</td>
                            <td>admin@system.com</td>
                            <td><span class="badge bg-warning">Modification</span></td>
                            <td>Paramètres système mis à jour</td>
                        </tr>
                        <tr>
                            <td>12/09/2025 16:20</td>
                            <td>pierre.martin@email.com</td>
                            <td><span class="badge bg-primary">Inscription</span></td>
                            <td>Nouveau compte locataire</td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- Actions rapides -->
    <div class="card mt-4">
        <div class="card-header">
            <h5 class="mb-0">
                <i class="fas fa-bolt me-2"></i>Actions Rapides
            </h5>
        </div>
        <div class="card-body">
            <div class="row">
                <div class="col-md-6 mb-2">
                    <button class="btn btn-outline-primary w-100">
                        <i class="fas fa-database me-2"></i>Sauvegarde Base de Données
                    </button>
                </div>
                <div class="col-md-6 mb-2">
                    <button class="btn btn-outline-warning w-100">
                        <i class="fas fa-broom me-2"></i>Nettoyer les Logs
                    </button>
                </div>
                <div class="col-md-6 mb-2">
                    <button class="btn btn-outline-info w-100">
                        <i class="fas fa-envelope me-2"></i>Envoyer Notifications
                    </button>
                </div>
                <div class="col-md-6 mb-2">
                    <button class="btn btn-outline-secondary w-100">
                        <i class="fas fa-sync me-2"></i>Synchroniser Données
                    </button>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
function loadAdminSection(section) {
    const contentDiv = document.getElementById('adminContent');

    switch(section) {
        case 'users':
            contentDiv.innerHTML = `
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0"><i class="fas fa-users me-2"></i>Gestion des Utilisateurs</h5>
                    </div>
                    <div class="card-body">
                        <div class="mb-3">
                            <button class="btn btn-primary me-2">
                                <i class="fas fa-plus me-1"></i>Nouvel Utilisateur
                            </button>
                            <button class="btn btn-outline-secondary">
                                <i class="fas fa-download me-1"></i>Exporter Liste
                            </button>
                        </div>
                        <div class="table-responsive">
                            <table class="table table-striped">
                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Nom</th>
                                        <th>Email</th>
                                        <th>Rôle</th>
                                        <th>Statut</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>001</td>
                                        <td>Jean Propriétaire</td>
                                        <td>jean.proprietaire@email.com</td>
                                        <td><span class="badge bg-success">Propriétaire</span></td>
                                        <td><span class="badge bg-success">Actif</span></td>
                                        <td>
                                            <button class="btn btn-sm btn-outline-warning">Modifier</button>
                                            <button class="btn btn-sm btn-outline-danger">Suspendre</button>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td>002</td>
                                        <td>Marie Locataire</td>
                                        <td>marie.locataire@email.com</td>
                                        <td><span class="badge bg-info">Locataire</span></td>
                                        <td><span class="badge bg-success">Actif</span></td>
                                        <td>
                                            <button class="btn btn-sm btn-outline-warning">Modifier</button>
                                            <button class="btn btn-sm btn-outline-danger">Suspendre</button>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            `;
            break;

        case 'reports':
            contentDiv.innerHTML = `
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0"><i class="fas fa-chart-bar me-2"></i>Rapports et Statistiques</h5>
                    </div>
                    <div class="card-body">
                        <div class="row mb-4">
                            <div class="col-md-3">
                                <select class="form-select">
                                    <option>Type de rapport</option>
                                    <option>Revenus mensuels</option>
                                    <option>Taux d'occupation</option>
                                    <option>Paiements en retard</option>
                                </select>
                            </div>
                            <div class="col-md-3">
                                <input type="date" class="form-control" placeholder="Date début">
                            </div>
                            <div class="col-md-3">
                                <input type="date" class="form-control" placeholder="Date fin">
                            </div>
                            <div class="col-md-3">
                                <button class="btn btn-primary w-100">
                                    <i class="fas fa-chart-line me-1"></i>Générer
                                </button>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-6">
                                <div class="card">
                                    <div class="card-body text-center">
                                        <h5>Revenus ce Mois</h5>
                                        <h3 class="text-success">€15,230</h3>
                                        <small class="text-muted">+12% par rapport au mois dernier</small>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="card">
                                    <div class="card-body text-center">
                                        <h5>Taux d'Occupation</h5>
                                        <h3 class="text-info">87%</h3>
                                        <small class="text-muted">89 unités sur 102</small>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            `;
            break;

        case 'config':
            contentDiv.innerHTML = `
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0"><i class="fas fa-cogs me-2"></i>Configuration Système</h5>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-md-6">
                                <h6>Paramètres Généraux</h6>
                                <div class="form-check mb-2">
                                    <input class="form-check-input" type="checkbox" id="autoNotif" checked>
                                    <label class="form-check-label" for="autoNotif">
                                        Notifications automatiques
                                    </label>
                                </div>
                                <div class="form-check mb-2">
                                    <input class="form-check-input" type="checkbox" id="backupAuto" checked>
                                    <label class="form-check-label" for="backupAuto">
                                        Sauvegarde automatique
                                    </label>
                                </div>
                                <div class="form-check mb-3">
                                    <input class="form-check-input" type="checkbox" id="maintenance">
                                    <label class="form-check-label" for="maintenance">
                                        Mode maintenance
                                    </label>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <h6>Paramètres de Paiement</h6>
                                <div class="mb-2">
                                    <label class="form-label">Délai de grâce (jours)</label>
                                    <input type="number" class="form-control" value="5">
                                </div>
                                <div class="mb-2">
                                    <label class="form-label">Frais de retard (%)</label>
                                    <input type="number" class="form-control" value="2">
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">Devise par défaut</label>
                                    <select class="form-select">
                                        <option>EUR (€)</option>
                                        <option>USD ($)</option>
                                    </select>
                                </div>
                            </div>
                        </div>

                        <hr>

                        <div class="text-end">
                            <button class="btn btn-outline-secondary me-2">Annuler</button>
                            <button class="btn btn-primary">
                                <i class="fas fa-save me-1"></i>Sauvegarder
                            </button>
                        </div>
                    </div>
                </div>
            `;
            break;
    }
}
</script>