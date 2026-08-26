package gestionaffectations.controller;

import gestionaffectations.dao.AffecterDAO;
import gestionaffectations.dao.EmployeDAO;
import gestionaffectations.dao.LieuDAO;
import gestionaffectations.model.Affecter;
import gestionaffectations.model.Employe;
import gestionaffectations.model.Lieu;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Contrôleur pour l'entité Affecter (association Employe <-> Lieu avec une date).
 * URL de base : /affectations
 */
@WebServlet("/affectations")
public class AffecterServlet extends HttpServlet {

    private final AffecterDAO affecterDAO = new AffecterDAO();
    private final EmployeDAO employeDAO = new EmployeDAO();
    private final LieuDAO lieuDAO = new LieuDAO();

    // Format utilisé par les champs <input type="date"> HTML (yyyy-MM-dd)
    private static final SimpleDateFormat FORMAT_DATE = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                afficherFormulaire(request, response);
                break;
            case "edit":
                afficherFormulaireModification(request, response);
                break;
            case "delete":
                supprimer(request, response);
                break;
            default:
                lister(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try {
            if ("insert".equals(action)) {
                inserer(request, response);
            } else if ("update".equals(action)) {
                modifier(request, response);
            } else {
                lister(request, response);
            }
        } catch (ParseException e) {
            request.setAttribute("erreur", "Format de date invalide.");
            afficherFormulaire(request, response);
        }
    }

    private void lister(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Affecter> affectations = affecterDAO.findAll();
        request.setAttribute("affectations", affectations);
        request.getRequestDispatcher("/WEB-INF/views/affecter/liste.jsp").forward(request, response);
    }

    /** Affiche le formulaire vide, avec les listes déroulantes employés/lieux */
    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        chargerListesDeroulantes(request);
        request.getRequestDispatcher("/WEB-INF/views/affecter/form.jsp").forward(request, response);
    }

    /** Affiche le formulaire pré-rempli pour modifier la date d'une affectation existante */
    private void afficherFormulaireModification(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codeEmp = request.getParameter("codeEmp");
        String codeLieu = request.getParameter("codeLieu");
        Affecter affecter = affecterDAO.findById(codeEmp, codeLieu);
        request.setAttribute("affecter", affecter);
        if (affecter != null) {
            request.setAttribute("dateFormatee", FORMAT_DATE.format(affecter.getDate()));
        }
        chargerListesDeroulantes(request);
        request.getRequestDispatcher("/WEB-INF/views/affecter/form.jsp").forward(request, response);
    }

    /** Charge la liste des employés et des lieux pour les <select> du formulaire */
    private void chargerListesDeroulantes(HttpServletRequest request) {
        request.setAttribute("listeEmployes", employeDAO.findAll());
        request.setAttribute("listeLieux", lieuDAO.findAll());
    }

    private void inserer(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ParseException {
        String codeEmp = request.getParameter("codeEmp");
        String codeLieu = request.getParameter("codeLieu");
        Date date = FORMAT_DATE.parse(request.getParameter("date"));

        Employe employe = employeDAO.findByCode(codeEmp);
        Lieu lieu = lieuDAO.findByCode(codeLieu);

        Affecter affecter = new Affecter(employe, lieu, date);
        affecterDAO.save(affecter);
        response.sendRedirect("affectations");
    }

    /** Seule la date peut être modifiée ; codeEmp/codeLieu restent fixes (clé composite) */
    private void modifier(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ParseException {
        String codeEmp = request.getParameter("codeEmp");
        String codeLieu = request.getParameter("codeLieu");
        Date date = FORMAT_DATE.parse(request.getParameter("date"));

        Affecter affecter = affecterDAO.findById(codeEmp, codeLieu);
        if (affecter != null) {
            affecter.setDate(date);
            affecterDAO.update(affecter);
        }
        response.sendRedirect("affectations");
    }

    private void supprimer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String codeEmp = request.getParameter("codeEmp");
        String codeLieu = request.getParameter("codeLieu");
        affecterDAO.delete(codeEmp, codeLieu);
        response.sendRedirect("affectations");
    }
}
