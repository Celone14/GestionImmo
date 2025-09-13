<%@ include file="../layout/header.jsp" %>
<c:set var="pageTitle" value="Changer le mot de passe" scope="request"/>
<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card">
            <div class="card-header">
                <h3 class="text-center">Changer le mot de passe</h3>
            </div>
            <div class="card-body">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>
                <c:if test="${not empty success}">
                    <div class="alert alert-success">${success}</div>
                </c:if>

                <form action="${pageContext.request.contextPath}/auth/change-password" method="post">
                    <div class="mb-3">
                        <label for="ancienMotDePasse" class="form-label">Ancien mot de passe *</label>
                        <div class="input-group">
                            <input type="password" class="form-control" id="ancienMotDePasse"
                                   name="ancienMotDePasse" required>
                            <button type="button" class="btn btn-outline-secondary toggle-password"
                                    data-target="#ancienMotDePasse">
                                <i class="fas fa-eye"></i>
                            </button>
                        </div>
                    </div>

                    <div class="mb-3">
                        <label for="nouveauMotDePasse" class="form-label">Nouveau mot de passe *</label>
                        <div class="input-group">
                            <input type="password" class="form-control" id="nouveauMotDePasse"
                                   name="nouveauMotDePasse" required minlength="6">
                            <button type="button" class="btn btn-outline-secondary toggle-password"
                                    data-target="#nouveauMotDePasse">
                                <i class="fas fa-eye"></i>
                            </button>
                        </div>
                        <div class="form-text">Le mot de passe doit contenir au moins 6 caractères.</div>
                    </div>

                    <div class="mb-3">
                        <label for="confirmationMotDePasse" class="form-label">Confirmation du mot de passe *</label>
                        <div class="input-group">
                            <input type="password" class="form-control" id="confirmationMotDePasse"
                                   name="confirmationMotDePasse" required>
                            <button type="button" class="btn btn-outline-secondary toggle-password"
                                    data-target="#confirmationMotDePasse">
                                <i class="fas fa-eye"></i>
                            </button>
                        </div>
                    </div>

                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-primary">Changer le mot de passe</button>
                        <a href="${pageContext.request.contextPath}/auth/profile" class="btn btn-secondary">
                            Annuler
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>