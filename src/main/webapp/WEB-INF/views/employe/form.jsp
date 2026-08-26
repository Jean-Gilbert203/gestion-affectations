<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${employe != null ? 'Modifier' : 'Nouvel'} employé — Registre RH</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="topbar">
    <div class="topbar__inner">
        <a href="${pageContext.request.contextPath}/index.jsp" class="topbar__brand">REGISTRE&nbsp;RH</a>
        <nav class="topbar__nav">
            <a href="${pageContext.request.contextPath}/employes" class="active">Employés</a>
            <a href="${pageContext.request.contextPath}/lieux">Lieux</a>
            <a href="${pageContext.request.contextPath}/affectations">Affectations</a>
        </nav>
    </div>
</div>

<div class="page">
    <div class="page__header">
        <div>
            <p class="page__eyebrow">${employe != null ? 'Modification' : 'Nouvelle fiche'}</p>
            <h1 class="page__title">${employe != null ? 'Modifier un employé' : 'Ajouter un employé'}</h1>
        </div>
    </div>

    <form action="${pageContext.request.contextPath}/employes" method="post" class="panel">
        <input type="hidden" name="action" value="${employe != null ? 'update' : 'insert'}">

        <label for="codeEmp">Code employé</label>
        <input type="text" id="codeEmp" name="codeEmp"
               value="${employe != null ? employe.codeEmp : ''}"
               ${employe != null ? 'readonly' : ''} required>

        <label for="nom">Nom</label>
        <input type="text" id="nom" name="nom" value="${employe != null ? employe.nom : ''}" required>

        <label for="prenom">Prénom</label>
        <input type="text" id="prenom" name="prenom" value="${employe != null ? employe.prenom : ''}">

        <label for="poste">Poste</label>
        <input type="text" id="poste" name="poste" value="${employe != null ? employe.poste : ''}">

        <div class="panel__actions">
            <button type="submit" class="btn btn--stamp" style="margin-bottom:0;">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/employes" class="btn btn--ghost" style="margin-bottom:0;">Annuler</a>
        </div>
    </form>
</div>

</body>
</html>
