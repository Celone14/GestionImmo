<%@ page contentType="text/html;charset=UTF-8" %>
<h2>Demande de Location</h2>
<p>Envoyez une demande pour une unité spécifique.</p>
<form method="post" action="${pageContext.request.contextPath}/demande">
    <label>Unité :</label><select name="uniteId"><option value="1">Unité A</option></select><br>
    <label>Message :</label><textarea name="message"></textarea><br>
    <button type="submit">Envoyer la demande</button>
</form>
