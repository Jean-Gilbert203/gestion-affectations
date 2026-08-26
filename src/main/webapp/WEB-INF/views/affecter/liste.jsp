<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Affectations — Registre RH</title>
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
            <p class="page__eyebrow">Historique des dispatches</p>
            <h1 class="page__title">Affectations</h1>
        </div>
    </div>

    <a href="${pageContext.request.contextPath}/affectations?action=new" class="btn btn--stamp">+ Nouvelle affectation</a>

    <table class="ledger">
        <tr>
            <th>Employé</th>
            <th>Lieu</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="a" items="${affectations}">
            <tr>
                <td>${a.employe.nom} ${a.employe.prenom} <span class="code">${a.employe.poste}</span></td>
                <td>${a.lieu.designation} <span class="code">${a.lieu.province}</span></td>
                <td><fmt:formatDate value="${a.date}" pattern="dd/MM/yyyy" /></td>
                <td class="row-actions">
                    <a href="${pageContext.request.contextPath}/affectations?action=edit&codeEmp=${a.employe.codeEmp}&codeLieu=${a.lieu.codeLieu}" title="Modifier"><svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M17 3a2.85 2.83 0 1 1 4 4L7.5 20.5 2 22l1.5-5.5Z"/></svg></a>
                    <a href="${pageContext.request.contextPath}/affectations?action=delete&codeEmp=${a.employe.codeEmp}&codeLieu=${a.lieu.codeLieu}"
                       class="danger"
                       data-confirm="Supprimer cette affectation (${a.employe.nom} → ${a.lieu.designation}) ?"
                       title="Supprimer">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2m3 0-1 14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2L4 6h16Z"/></svg>
                    </a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty affectations}">
            <tr class="empty-row">
                <td colspan="4">Aucune affectation enregistrée pour l'instant.</td>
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
