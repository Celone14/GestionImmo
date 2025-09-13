<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<h2>Offres de Location Disponibles</h2>
<c:forEach items="${unites}" var="unite">
    <div class="card mb-3">
        <div class="card-body">
            <h5>${unite.numeroUnite} - ${unite.immeuble.nom}</h5>
            <p>${unite.superficie} m² • ${unite.nombrePieces} pièces • ${unite.loyerMensuel} €/mois</p>
            <a href="${pageContext.request.contextPath}/page?v=demande&uniteId=${unite.id}" class="btn btn-primary">Demander cette unité</a>
        </div>
    </div>
</c:forEach>