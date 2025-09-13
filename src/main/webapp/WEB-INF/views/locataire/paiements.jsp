<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<h2>Mes Paiements</h2>
<table class="table table-bordered">
    <thead>
        <tr>
            <th>Date</th>
            <th>Montant</th>
            <th>Statut</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${paiements}" var="paiement">
            <tr>
                <td>${paiement.datePaiement}</td>
                <td>${paiement.montant} €</td>
                <td>${paiement.statut}</td>
            </tr>
        </c:forEach>
    </tbody>
</table>