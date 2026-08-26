/**
 * Remplace window.confirm() par une fenêtre modale stylée cohérente
 * avec le design "registre" du projet.
 *
 * Usage dans le HTML : sur un <a>, remplacer
 *   onclick="return confirm('Supprimer ?');"
 * par simplement :
 *   data-confirm="Supprimer ?"
 * Le lien continue de fonctionner normalement (même href), seule
 * la confirmation change d'apparence.
 */
document.addEventListener("DOMContentLoaded", function () {
    var overlay = document.getElementById("confirmModal");
    if (!overlay) return;

    var messageEl = overlay.querySelector(".modal-box__message");
    var btnConfirmer = overlay.querySelector("[data-modal-confirm]");
    var btnAnnuler = overlay.querySelector("[data-modal-cancel]");
    var lienEnAttente = null;

    document.querySelectorAll("a[data-confirm]").forEach(function (lien) {
        lien.addEventListener("click", function (event) {
            event.preventDefault();
            lienEnAttente = lien;
            messageEl.textContent = lien.getAttribute("data-confirm");
            overlay.classList.add("is-open");
        });
    });

    function fermerModale() {
        overlay.classList.remove("is-open");
        lienEnAttente = null;
    }

    btnConfirmer.addEventListener("click", function () {
        if (lienEnAttente) {
            window.location.href = lienEnAttente.getAttribute("href");
        }
        fermerModale();
    });

    btnAnnuler.addEventListener("click", fermerModale);

    overlay.addEventListener("click", function (event) {
        if (event.target === overlay) fermerModale();
    });

    document.addEventListener("keydown", function (event) {
        if (event.key === "Escape") fermerModale();
    });
});
