<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${affecter != null ? 'Modifier' : 'Nouvelle'} affectation — Registre RH</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="topbar">
    <div class="topbar__inner">
        <a href="${pageContext.request.contextPath}/index.jsp" class="topbar__brand">REGISTRE&nbsp;RH</a>
        <nav class="topbar__nav">
            <a href="${pageContext.request.contextPath}/employes">Employés</a>
            <a href="${pageContext.request.contextPath}/lieux">Lieux</a>
            <a href="${pageContext.request.contextPath}/affectations" class="active">Affectations</a>
        </nav>
    </div>
</div>

<div class="page">
    <div class="page__header">
        <div>
            <p class="page__eyebrow">${affecter != null ? 'Modification' : 'Nouveau dispatch'}</p>
            <h1 class="page__title">${affecter != null ? 'Modifier une affectation' : 'Ajouter une affectation'}</h1>
        </div>
    </div>

    <c:if test="${erreur != null}">
        <p class="erreur" style="max-width:460px;">${erreur}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/affectations" method="post" class="panel">
        <input type="hidden" name="action" value="${affecter != null ? 'update' : 'insert'}">

        <label for="codeEmp">Employé</label>
        <select id="codeEmp" name="codeEmp" ${affecter != null ? 'disabled' : ''} required>
            <option value="">— Choisir un employé —</option>
            <c:forEach var="e" items="${listeEmployes}">
                <option value="${e.codeEmp}"
                    ${affecter != null && affecter.employe.codeEmp == e.codeEmp ? 'selected' : ''}>
                    ${e.nom} ${e.prenom} (${e.codeEmp})
                </option>
            </c:forEach>
        </select>
        <c:if test="${affecter != null}">
            <input type="hidden" name="codeEmp" value="${affecter.employe.codeEmp}">
        </c:if>

        <label for="codeLieu">Lieu</label>
        <select id="codeLieu" name="codeLieu" ${affecter != null ? 'disabled' : ''} required>
            <option value="">— Choisir un lieu —</option>
            <c:forEach var="l" items="${listeLieux}">
                <option value="${l.codeLieu}"
                    ${affecter != null && affecter.lieu.codeLieu == l.codeLieu ? 'selected' : ''}>
                    ${l.designation} (${l.province})
                </option>
            </c:forEach>
        </select>
        <c:if test="${affecter != null}">
            <input type="hidden" name="codeLieu" value="${affecter.lieu.codeLieu}">
        </c:if>

        <label for="date">Date d'affectation</label>
        <input type="date" id="date" name="date" value="${dateFormatee != null ? dateFormatee : ''}" required>

        <div class="panel__actions">
            <button type="submit" class="btn btn--stamp" style="margin-bottom:0;">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/affectations" class="btn btn--ghost" style="margin-bottom:0;">Annuler</a>
        </div>
    </form>
</div>

</body>
</html>
