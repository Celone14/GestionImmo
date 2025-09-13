<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<h2>Mes Contrats de Location</h2>
<c:forEach items="${contrats}" var="contrat">
    <div class="card mb-3">
        <div class="card-body">
            <h5>Contrat #${contrat.id}</h5>
            <p>Unité : ${contrat.uniteLocation.numeroUnite}</p>
            <p>Loyer : ${contrat.loyerMensuel} €</p>
            <p>Statut : ${contrat.statut}</p>
        </div>
    </div>
</c:forEach>