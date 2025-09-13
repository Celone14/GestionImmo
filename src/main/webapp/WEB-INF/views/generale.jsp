<%@ include file="layout/header.jsp" %>
<c:set var="pageTitle" value="Erreur" scope="request"/>
<div class="row justify-content-center">
    <div class="col-md-6 text-center">
        <div class="card">
            <div class="card-body">
                <h1>😕</h1>
                <h3>Une erreur s'est produite</h3>
                <p class="text-muted">Désolé, une erreur inattendue s'est produite. Notre équipe a été notifiée.</p>

                <c:if test="${not empty errorMessage}">
                    <div class="alert alert-info mt-3">
                        <strong>Détails:</strong> ${errorMessage}
                    </div>
                </c:if>

                <div class="mt-4">
                    <a href="${pageContext.request.contextPath}" class="btn btn-primary me-2">
                        Retour à l'accueil
                    </a>
                    <a href="javascript:history.back()" class="btn btn-outline-secondary">
                        Retour en arrière
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>
<%@ include file="layout/footer.jsp" %>