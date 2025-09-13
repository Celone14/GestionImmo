<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h2>Mes Immeubles</h2>
<p>Gérer les immeubles enregistrés dans votre portefeuille.</p>

<div class="mb-3">
    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalAjoutImmeuble">
        <i class="fas fa-plus me-1"></i>Ajouter un Immeuble
    </button>
    <button class="btn btn-outline-secondary ms-2">
        <i class="fas fa-download me-1"></i>Exporter
    </button>
</div>

<!-- Liste des immeubles -->
<div class="row">
    <!-- Immeuble 1 -->
    <div class="col-md-6 col-lg-4 mb-4">
        <div class="card h-100">
            <div class="card-header bg-primary text-white">
                <h5 class="card-title mb-0">
                    <i class="fas fa-building me-2"></i>Résidence Les Jardins
                </h5>
            </div>
            <div class="card-body">
                <p class="card-text">
                    <i class="fas fa-map-marker-alt me-2"></i>
                    123 Avenue de la République, 75011 Paris
                </p>
                <p class="card-text">
                    <small class="text-muted">Immeuble moderne avec ascenseur, parking souterrain et espaces verts.</small>
                </p>
                <div class="d-flex justify-content-between align-items-center">
                    <span class="badge bg-info">12 unités</span>
                    <span class="badge bg-success">8 occupées</span>
                </div>
            </div>
            <div class="card-footer">
                <div class="btn-group w-100" role="group">
                    <button class="btn btn-sm btn-outline-primary" title="Voir les unités">
                        <i class="fas fa-door-open"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-danger" title="Supprimer">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
            </div>
        </div>
    </div>

    <!-- Immeuble 2 -->
    <div class="col-md-6 col-lg-4 mb-4">
        <div class="card h-100">
            <div class="card-header bg-success text-white">
                <h5 class="card-title mb-0">
                    <i class="fas fa-building me-2"></i>Villa Moderne
                </h5>
            </div>
            <div class="card-body">
                <p class="card-text">
                    <i class="fas fa-map-marker-alt me-2"></i>
                    456 Rue de la Paix, 92200 Neuilly-sur-Seine
                </p>
                <p class="card-text">
                    <small class="text-muted">Villa rénovée avec jardin privé, proche des transports en commun.</small>
                </p>
                <div class="d-flex justify-content-between align-items-center">
                    <span class="badge bg-info">6 unités</span>
                    <span class="badge bg-success">5 occupées</span>
                </div>
            </div>
            <div class="card-footer">
                <div class="btn-group w-100" role="group">
                    <button class="btn btn-sm btn-outline-primary" title="Voir les unités">
                        <i class="fas fa-door-open"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-danger" title="Supprimer">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
            </div>
        </div>
    </div>

    <!-- Immeuble 3 -->
    <div class="col-md-6 col-lg-4 mb-4">
        <div class="card h-100">
            <div class="card-header bg-warning text-dark">
                <h5 class="card-title mb-0">
                    <i class="fas fa-building me-2"></i>Complexe Central
                </h5>
            </div>
            <div class="card-body">
                <p class="card-text">
                    <i class="fas fa-map-marker-alt me-2"></i>
                    789 Boulevard Saint-Germain, 75006 Paris
                </p>
                <p class="card-text">
                    <small class="text-muted">Immeuble historique rénové, centre-ville, tous commerces à proximité.</small>
                </p>
                <div class="d-flex justify-content-between align-items-center">
                    <span class="badge bg-info">20 unités</span>
                    <span class="badge bg-success">18 occupées</span>
                </div>
            </div>
            <div class="card-footer">
                <div class="btn-group w-100" role="group">
                    <button class="btn btn-sm btn-outline-primary" title="Voir les unités">
                        <i class="fas fa-door-open"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-warning" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </button>
                    <button class="btn btn-sm btn-outline-danger" title="Supprimer">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Statistiques -->
<div class="row mt-4">
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-primary">3</h5>
                <p class="card-text">Total Immeubles</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-info">38</h5>
                <p class="card-text">Total Unités</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-success">31</h5>
                <p class="card-text">Unités Occupées</p>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card text-center">
            <div class="card-body">
                <h5 class="card-title text-warning">81.6%</h5>
                <p class="card-text">Taux d'Occupation</p>
            </div>
        </div>
    </div>
</div>

<!-- Modal d'ajout d'immeuble -->
<div class="modal fade" id="modalAjoutImmeuble" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">
                    <i class="fas fa-plus me-2"></i>Ajouter un Nouvel Immeuble
                </h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <form>
                    <div class="mb-3">
                        <label for="nom" class="form-label">Nom de l'immeuble</label>
                        <input type="text" class="form-control" id="nom" name="nom" required>
                    </div>
                    <div class="mb-3">
                        <label for="adresse" class="form-label">Adresse complète</label>
                        <textarea class="form-control" id="adresse" name="adresse" rows="2" required></textarea>
                    </div>
                    <div class="mb-3">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" rows="3"></textarea>
                    </div>
                    <div class="mb-3">
                        <label for="nombreUnites" class="form-label">Nombre d'unités</label>
                        <input type="number" class="form-control" id="nombreUnites" name="nombreUnites" min="1" required>
                    </div>
                </form>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Annuler</button>
                <button type="button" class="btn btn-primary">
                    <i class="fas fa-save me-1"></i>Ajouter
                </button>
            </div>
        </div>
    </div>
</div>