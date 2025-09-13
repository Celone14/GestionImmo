<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<h2>Demande de Location</h2>
<form method="post" action="${pageContext.request.contextPath}/locataire/demande">
    <input type="hidden" name="uniteId" value="${param.uniteId}" />
    <div class="mb-3">
        <label for="message">Message au propriétaire</label>
        <textarea name="message" class="form-control" rows="4" required></textarea>
    </div>
    <button type="submit" class="btn btn-success">Envoyer la demande</button>
</form>