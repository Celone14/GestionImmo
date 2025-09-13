<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<h2>Contrats de Location</h2>
<p>Suivi des contrats, paiements et relances.</p>

<div class="table-responsive">
    <table class="table table-striped">
        <thead class="table-dark">
            <tr>
                <th>Locataire</th>
                <th>Unité</th>
                <th>Montant</th>
                <th>Statut</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>Jean Dupont</td>
                <td>Appartement A-101</td>
                <td>450€</td>
                <td><span class="badge bg-success">Payé</span></td>
            </tr>
            <tr>
                <td>Marie Leroy</td>
                <td>Studio B-203</td>
                <td>380€</td>
                <td><span class="badge bg-warning text-dark">En retard</span></td>
            </tr>
            <tr>
                <td>Pierre Martin</td>
                <td>Appartement C-305</td>
                <td>520€</td>
                <td><span class="badge bg-success">Payé</span></td>
            </tr>
        </tbody>
    </table>
</div>

<div class="mt-3">
    <button class="btn btn-primary">
        <i class="fas fa-plus me-1"></i>Nouveau Contrat
    </button>
    <button class="btn btn-outline-secondary ms-2">
        <i class="fas fa-download me-1"></i>Exporter
    </button>
</div>