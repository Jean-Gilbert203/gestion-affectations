<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${lieu != null ? 'Modifier' : 'Nouveau'} lieu — Registre RH</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="topbar">
    <div class="topbar__inner">
        <a href="${pageContext.request.contextPath}/index.jsp" class="topbar__brand">REGISTRE&nbsp;RH</a>
        <nav class="topbar__nav">
            <a href="${pageContext.request.contextPath}/employes">Employés</a>
            <a href="${pageContext.request.contextPath}/lieux" class="active">Lieux</a>
            <a href="${pageContext.request.contextPath}/affectations">Affectations</a>
        </nav>
    </div>
</div>

<div class="page">
    <div class="page__header">
        <div>
            <p class="page__eyebrow">${lieu != null ? 'Modification' : 'Nouveau site'}</p>
            <h1 class="page__title">${lieu != null ? 'Modifier un lieu' : 'Ajouter un lieu'}</h1>
        </div>
    </div>

    <form action="${pageContext.request.contextPath}/lieux" method="post" class="panel">
        <input type="hidden" name="action" value="${lieu != null ? 'update' : 'insert'}">

        <label for="codeLieu">Code lieu</label>
        <input type="text" id="codeLieu" name="codeLieu"
               value="${lieu != null ? lieu.codeLieu : ''}"
               ${lieu != null ? 'readonly' : ''} required>

        <label for="designation">Désignation</label>
        <input type="text" id="designation" name="designation" value="${lieu != null ? lieu.designation : ''}" required>

        <label for="province">Province</label>
        <input type="text" id="province" name="province" value="${lieu != null ? lieu.province : ''}">

        <div class="panel__actions">
            <button type="submit" class="btn btn--stamp" style="margin-bottom:0;">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/lieux" class="btn btn--ghost" style="margin-bottom:0;">Annuler</a>
        </div>
    </form>
</div>

</body>
</html>
