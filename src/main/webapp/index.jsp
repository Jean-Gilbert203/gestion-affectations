<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registre RH — Gestion des affectations</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>

<div class="topbar">
    <div class="topbar__inner">
        <a href="index.jsp" class="topbar__brand">REGISTRE&nbsp;RH</a>
        <nav class="topbar__nav">
            <a href="employes">Employés</a>
            <a href="lieux">Lieux</a>
            <a href="affectations">Affectations</a>
        </nav>
    </div>
</div>

<div class="page">
    <div class="hero">
        <div class="hero__stamp">AFFECT&nbsp;·&nbsp;RH</div>
        <p class="hero__eyebrow">Suivi des ressources humaines</p>
        <h1 class="hero__title">Qui est affecté où, et depuis quand.</h1>
        <p class="hero__lead">
            Un registre unique pour vos employés, vos lieux d'intervention,
            et l'historique de leurs affectations.
        </p>

        <div class="manifest-grid">
            <a href="employes" class="manifest-card">
                <span class="manifest-card__tag">EMP</span>
                <div class="manifest-card__title">Employés</div>
                <div class="manifest-card__desc">Fiches, postes, recherche par code ou nom.</div>
            </a>
            <a href="lieux" class="manifest-card">
                <span class="manifest-card__tag">LIEU</span>
                <div class="manifest-card__title">Lieux</div>
                <div class="manifest-card__desc">Sites et provinces où les employés interviennent.</div>
            </a>
            <a href="affectations" class="manifest-card">
                <span class="manifest-card__tag">AFFECT</span>
                <div class="manifest-card__title">Affectations</div>
                <div class="manifest-card__desc">Qui est envoyé où, et à quelle date.</div>
            </a>
        </div>
    </div>
</div>

</body>
</html>
