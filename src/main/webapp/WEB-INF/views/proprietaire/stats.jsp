<%@ include file="../layout/header.jsp" %>
<c:set var="pageTitle" value="Statistiques" scope="request"/>
<div class="row">
    <div class="col-12">
        <h2 class="mb-4">Statistiques et Rapports</h2>

        <div class="row mb-4">
            <div class="col-md-3">
                <div class="card bg-primary text-white text-center">
                    <div class="card-body">
                        <h3>${stats.totalUsers}</h3>
                        <p>Utilisateurs total</p>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card bg-success text-white text-center">
                    <div class="card-body">
                        <h3>${stats.totalImmeubles}</h3>
                        <p>Immeubles</p>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card bg-info text-white text-center">
                    <div class="card-body">
                        <h3>${stats.totalUnites}</h3>
                        <p>Unités</p>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card bg-warning text-white text-center">
                    <div class="card-body">
                        <h3>${stats.tauxOccupation}%</h3>
                        <p>Taux d'occupation</p>
                    </div>
                </div>
            </div>
        </div>

        <div class="row">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">
                        <h5>Répartition des utilisateurs</h5>
                    </div>
                    <div class="card-body">
                        <canvas id="userStatsChart" width="400" height="200"></canvas>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">
                        <h5>Évolution mensuelle</h5>
                    </div>
                    <div class="card-body">
                        <canvas id="monthlyStatsChart" width="400" height="200"></canvas>
                    </div>
                </div>
            </div>
        </div>

        <div class="card mt-4">
            <div class="card-header">
                <h5>Rapports détaillés</h5>
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-4">
                        <div class="list-group">
                            <a href="#" class="list-group-item list-group-item-action">
                                <i class="fas fa-download me-2"></i>
                                Rapport des locations
                            </a>
                            <a href="#" class="list-group-item list-group-item-action">
                                <i class="fas fa-download me-2"></i>
                                Rapport financier
                            </a>
                            <a href="#" class="list-group-item list-group-item-action">
                                <i class="fas fa-download me-2"></i>
                                Rapport des utilisateurs
                            </a>
                        </div>
                    </div>
                    <div class="col-md-8">
                        <form class="row g-3">
                            <div class="col-md-6">
                                <label for="dateDebut" class="form-label">Date de début</label>
                                <input type="date" class="form-control" id="dateDebut">
                            </div>
                            <div class="col-md-6">
                                <label for="dateFin" class="form-label">Date de fin</label>
                                <input type="date" class="form-control" id="dateFin">
                            </div>
                            <div class="col-12">
                                <button type="submit" class="btn btn-primary">
                                    <i class="fas fa-download me-2"></i>
                                    Générer le rapport
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script>
document.addEventListener('DOMContentLoaded', function() {
    // User stats chart
    const userCtx = document.getElementById('userStatsChart').getContext('2d');
    new Chart(userCtx, {
        type: 'pie',
        data: {
            labels: ['Administrateurs', 'Propriétaires', 'Locataires'],
            datasets: [{
                data: [${stats.adminCount}, ${stats.proprietaireCount}, ${stats.locataireCount}],
                backgroundColor: ['#dc3545', '#0d6efd', '#198754']
            }]
        }
    });

    // Monthly stats chart
    const monthlyCtx = document.getElementById('monthlyStatsChart').getContext('2d');
    new Chart(monthlyCtx, {
        type: 'line',
        data: {
            labels: ${stats.monthlyLabels},
            datasets: [{
                label: 'Nouvelles locations',
                data: ${stats.monthlyData},
                borderColor: '#0d6efd',
                tension: 0.1
            }]
        }
    });
});
</script>
<%@ include file="../layout/footer.jsp" %>