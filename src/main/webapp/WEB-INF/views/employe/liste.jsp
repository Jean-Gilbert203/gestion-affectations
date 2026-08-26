<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Employés — Registre RH</title>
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
            <p class="page__eyebrow">Fiches individuelles</p>
            <h1 class="page__title">Employés</h1>
        </div>
    </div>

    <div class="search-bar">
        <form action="${pageContext.request.contextPath}/employes" method="get" style="display:flex; gap:8px;">
            <input type="hidden" name="action" value="search">
            <input type="text" name="motCle" placeholder="Rechercher par code ou nom..."
                   value="${motCle != null ? motCle : ''}">
            <button type="submit" class="btn btn--stamp" style="margin-bottom:0;" title="Rechercher"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="11" cy="11" r="8"/><path d="m21 21-4.3-4.3"/></svg></button>
        </form>
        <a href="${pageContext.request.contextPath}/employes" class="search-bar__reset" title="Réinitialiser"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 12a9 9 0 1 0 3-6.7L3 8"/><path d="M3 3v5h5"/></svg></a>
    </div>

    <a href="${pageContext.request.contextPath}/employes?action=new" class="btn btn--stamp">+ Nouvel employé</a>

    <table class="ledger">
        <tr>
            <th>Code</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Poste</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="emp" items="${employes}">
            <tr>
                <td><span class="code">${emp.codeEmp}</span></td>
                <td>${emp.nom}</td>
                <td>${emp.prenom}</td>
                <td>${emp.poste}</td>
                <td class="row-actions">
                    <a href="${pageContext.request.contextPath}/employes?action=edit&codeEmp=${emp.codeEmp}" title="Modifier"><svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M17 3a2.85 2.83 0 1 1 4 4L7.5 20.5 2 22l1.5-5.5Z"/></svg></a>
                    <a href="${pageContext.request.contextPath}/employes?action=delete&codeEmp=${emp.codeEmp}"
                       class="danger"
                       data-confirm="Supprimer l'employé ${emp.nom} ${emp.prenom} ? Cette action est définitive." title="Supprimer"><svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2m3 0-1 14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2L4 6h16Z"/></svg></a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty employes}">
            <tr class="empty-row">
                <td colspan="5">Aucun employé enregistré pour l'instant.</td>
            </tr>
        </c:if>
    </table>
</div>

<div class="modal-overlay" id="confirmModal">
    <div class="modal-box">
        <p class="modal-box__eyebrow">Confirmation requise</p>
        <p class="modal-box__message"></p>
        <div class="modal-box__actions">
            <button type="button" class="btn btn--ghost" data-modal-cancel>Annuler</button>
            <button type="button" class="btn btn--danger-solid" data-modal-confirm>Supprimer</button>
        </div>
    </div>
</div>
<script src="${pageContext.request.contextPath}/assets/js/confirm.js"></script>

</body>
</html>
