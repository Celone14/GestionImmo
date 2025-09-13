<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<h2>Mon Profil</h2>
<form method="post" action="${pageContext.request.contextPath}/locataire/profil/update">
    <div class="mb-3">
        <label for="nomComplet">Nom complet</label>
        <input type="text" name="nomComplet" class="form-control" value="${locataire.nomComplet}" required />
    </div>
    <div class="mb-3">
        <label for="email">Adresse email</label>
        <input type="email" name="email" class="form-control" value="${locataire.email}" required />
    </div>
    <div class="mb-3">
        <label for="telephone">Téléphone</label>
        <input type="text" name="telephone" class="form-control" value="${locataire.telephone}" />
    </div>
    <button type="submit" class="btn btn-primary">Mettre à jour</button>
</form>