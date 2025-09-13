<%@ include file="../layout/header.jsp" %>
<c:set var="pageTitle" value="Gestion des Utilisateurs" scope="request"/>
<div class="d-flex justify-content-between align-items-center mb-4">
    <h2>Gestion des Utilisateurs</h2>
</div>

<div class="card">
    <div class="card-header">
        <ul class="nav nav-tabs card-header-tabs">
            <li class="nav-item">
                <a class="nav-link active" href="#">Tous les utilisateurs</a>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/admin/users?role=PROPRIETAIRE">Propriétaires</a>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/admin/users?role=LOCATAIRE">Locataires</a>
            </li>
        </ul>
    </div>
    <div class="card-body">
        <div class="table-responsive">
            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>Nom complet</th>
                        <th>Email</th>
                        <th>Téléphone</th>
                        <th>Rôle</th>
                        <th>Date création</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="user" items="${users}">
                        <tr>
                            <td>${user.nomComplet}</td>
                            <td>${user.email}</td>
                            <td>${user.telephone}</td>
                            <td>
                                <span class="badge
                                    ${user.role == 'ADMIN' ? 'bg-danger' :
                                      user.role == 'PROPRIETAIRE' ? 'bg-primary' : 'bg-success'}">
                                    ${user.role}
                                </span>
                            </td>
                            <td>
                                <fmt:formatDate value="${user.dateCreation}" pattern="dd/MM/yyyy"/>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/user/edit?id=${user.id}"
                                   class="btn btn-sm btn-outline-primary">Modifier</a>
                                <c:if test="${user.role != 'ADMIN' || adminCount > 1}">
                                    <form action="${pageContext.request.contextPath}/admin/user/delete" method="post" class="d-inline">
                                        <input type="hidden" name="id" value="${user.id}">
                                        <button type="submit" class="btn btn-sm btn-outline-danger"
                                                onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet utilisateur ?')">
                                            Supprimer
                                        </button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>