<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Lieux — Registre RH</title>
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
            <p class="page__eyebrow">Sites d'intervention</p>
            <h1 class="page__title">Lieux</h1>
        </div>
    </div>

    <a href="${pageContext.request.contextPath}/lieux?action=new" class="btn btn--stamp">+ Nouveau lieu</a>

    <table class="ledger">
        <tr>
            <th>Code</th>
            <th>Désignation</th>
            <th>Province</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="l" items="${lieux}">
            <tr>
                <td><span class="code">${l.codeLieu}</span></td>
                <td>${l.designation}</td>
                <td>${l.province}</td>
                <td class="row-actions">
                    <a href="${pageContext.request.contextPath}/lieux?action=edit&codeLieu=${l.codeLieu}" title="Modifier"><svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M17 3a2.85 2.83 0 1 1 4 4L7.5 20.5 2 22l1.5-5.5Z"/></svg></a>
                    <a href="${pageContext.request.contextPath}/lieux?action=delete&codeLieu=${l.codeLieu}"
                       class="danger"
                       data-confirm="Supprimer le lieu ${l.designation} ? Cette action est définitive."
                       title="Supprimer">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2m3 0-1 14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2L4 6h16Z"/></svg>
                    </a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty lieux}">
            <tr class="empty-row">
                <td colspan="4">Aucun lieu enregistré pour l'instant.</td>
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
