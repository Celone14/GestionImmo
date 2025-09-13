<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h2>Unités de Location</h2>
<p>Liste des unités disponibles dans vos immeubles.</p>

<div class="table-responsive">
    <table class="table table-striped">
        <thead class="table-dark">
            <tr>
                <th>Unité</th>
                <th>Type</th>
                <th>Superficie</th>
                <th>Loyer</th>
                <th>Statut</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>
                    <strong>Appartement A-101</strong><br>
                    <small class="text-muted">Bâtiment Principal</small>
                </td>
                <td>3 pièces</td>
                <td>75m²</td>
                <td>450€/mois</td>
                <td><span class="badge bg-danger">Occupé</span></td>
                <td>
                    <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                        <i class="fas fa-eye"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                </td>
            </tr>
            <tr>
                <td>
                    <strong>Studio B-203</strong><br>
                    <small class="text-muted">Bâtiment Est</small>
                </td>
                <td>1 pièce</td>
                <td>35m²</td>
                <td>380€/mois</td>
                <td><span class="badge bg-danger">Occupé</span></td>
                <td>
                    <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                        <i class="fas fa-eye"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                </td>
            </tr>
            <tr>
                <td>
                    <strong>Appartement C-305</strong><br>
                    <small class="text-muted">Bâtiment Ouest</small>
                </td>
                <td>4 pièces</td>
                <td>90m²</td>
                <td>520€/mois</td>
                <td><span class="badge bg-danger">Occupé</span></td>
                <td>
                    <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                        <i class="fas fa-eye"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                </td>
            </tr>
            <tr>
                <td>
                    <strong>Appartement A-102</strong><br>
                    <small class="text-muted">Bâtiment Principal</small>
                </td>
                <td>2 pièces</td>
                <td>55m²</td>
                <td>420€/mois</td>
                <td><span class="badge bg-success">Disponible</span></td>
                <td>
                    <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                        <i class="fas fa-eye"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                </td>
            </tr>
            <tr>
                <td>
                    <strong>Studio D-104</strong><br>
                    <small class="text-muted">Bâtiment Sud</small>
                </td>
                <td>1 pièce</td>
                <td>30m²</td>
                <td>350€/mois</td>
                <td><span class="badge bg-success">Disponible</span></td>
                <td>
                    <button class="btn btn-sm btn-outline-primary" title="Voir détails">
                        <i class="fas fa-eye"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                </td>
            </tr>
        </tbody>
    </table>
</div>

<div class="mt-3">
    <button class="btn btn-primary">
        <i class="fas fa-plus me-1"></i>Nouvelle Unité
    </button>
    <button class="btn btn-outline-secondary ms-2">
        <i class="fas fa-download me-1"></i>Exporter
    </button>
    <button class="btn btn-outline-info ms-2">
        <i class="fas fa-filter me-1"></i>Filtrer par Statut
    </button>
</div>

<!-- Statistiques rapides -->
<div class="row mt-4">
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-primary">5</h5>
                <p class="card-text">Total Unités</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-success">2</h5>
                <p class="card-text">Disponibles</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-danger">3</h5>
                <p class="card-text">Occupées</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-info">425€</h5>
                <p class="card-text">Loyer Moyen</p>
            </div>
        </div>
    </div>
</div>