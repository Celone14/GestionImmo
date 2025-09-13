<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h2>Mes Locations</h2>
<p>Historique de vos contrats et suivi des paiements.</p>

<div class="row mb-4">
    <div class="col-md-4">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-primary">2</h5>
                <p class="card-text">Contrats Actifs</p>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-success">830€</h5>
                <p class="card-text">Loyer Total/Mois</p>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-info">24</h5>
                <p class="card-text">Mois de Location</p>
            </div>
        </div>
    </div>
</div>

<!-- Contrats en cours -->
<div class="card mb-4">
    <div class="card-header">
        <h5 class="mb-0">
            <i class="fas fa-file-contract me-2"></i>Contrats en Cours
        </h5>
    </div>
    <div class="card-body">
        <div class="table-responsive">
            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>Unité</th>
                        <th>Début du Contrat</th>
                        <th>Loyer Mensuel</th>
                        <th>Dernier Paiement</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>
                            <strong>Studio B-203</strong><br>
                            <small class="text-muted">Résidence Les Jardins</small>
                        </td>
                        <td>15/01/2024</td>
                        <td>380€</td>
                        <td>01/09/2025</td>
                        <td><span class="badge bg-success">À jour</span></td>
                        <td>
                            <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                                <i class="fas fa-eye"></i>
                            </button>
                            <button class="btn btn-sm btn-outline-info" title="Historique">
                                <i class="fas fa-history"></i>
                            </button>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <strong>Appartement A-102</strong><br>
                            <small class="text-muted">Villa Moderne</small>
                        </td>
                        <td>01/03/2024</td>
                        <td>450€</td>
                        <td>01/09/2025</td>
                        <td><span class="badge bg-success">À jour</span></td>
                        <td>
                            <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                                <i class="fas fa-eye"></i>
                            </button>
                            <button class="btn btn-sm btn-outline-info" title="Historique">
                                <i class="fas fa-history"></i>
                            </button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Historique des paiements -->
<div class="card">
    <div class="card-header">
        <h5 class="mb-0">
            <i class="fas fa-money-bill-wave me-2"></i>Historique des Paiements Récents
        </h5>
    </div>
    <div class="card-body">
        <div class="table-responsive">
            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>Date</th>
                        <th>Unité</th>
                        <th>Montant</th>
                        <th>Type</th>
                        <th>Statut</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>01/09/2025</td>
                        <td>Studio B-203</td>
                        <td>380€</td>
                        <td>Loyer Septembre</td>
                        <td><span class="badge bg-success">Payé</span></td>
                    </tr>
                    <tr>
                        <td>01/09/2025</td>
                        <td>Appartement A-102</td>
                        <td>450€</td>
                        <td>Loyer Septembre</td>
                        <td><span class="badge bg-success">Payé</span></td>
                    </tr>
                    <tr>
                        <td>01/08/2025</td>
                        <td>Studio B-203</td>
                        <td>380€</td>
                        <td>Loyer Août</td>
                        <td><span class="badge bg-success">Payé</span></td>
                    </tr>
                    <tr>
                        <td>01/08/2025</td>
                        <td>Appartement A-102</td>
                        <td>450€</td>
                        <td>Loyer Août</td>
                        <td><span class="badge bg-success">Payé</span></td>
                    </tr>
                    <tr>
                        <td>01/07/2025</td>
                        <td>Studio B-203</td>
                        <td>380€</td>
                        <td>Loyer Juillet</td>
                        <td><span class="badge bg-success">Payé</span></td>
                    </tr>
                </tbody>
            </table>
        </div>
        <div class="text-center mt-3">
            <button class="btn btn-outline-primary">
                <i class="fas fa-download me-1"></i>Télécharger l'Historique Complet
            </button>
        </div>
    </div>
</div>