package gestionaffectations.controller;

import gestionaffectations.dao.EmployeDAO;
import gestionaffectations.model.Employe;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Contrôleur pour l'entité Employe : liste, ajout, modification, suppression,
 * et recherche par code ou par nom.
 * URL de base : /employes
 */
@WebServlet("/employes")
public class EmployeServlet extends HttpServlet {

    private final EmployeDAO employeDAO = new EmployeDAO();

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
            case "search":
                rechercher(request, response);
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

        if ("insert".equals(action)) {
            inserer(request, response);
        } else if ("update".equals(action)) {
            modifier(request, response);
        } else {
            lister(request, response);
        }
    }

    /** Affiche la liste complète des employés */
    private void lister(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Employe> employes = employeDAO.findAll();
        request.setAttribute("employes", employes);
        request.getRequestDispatcher("/WEB-INF/views/employe/liste.jsp").forward(request, response);
    }

    /** Affiche le formulaire vide pour créer un nouvel employé */
    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/employe/form.jsp").forward(request, response);
    }

    /** Affiche le formulaire pré-rempli pour modifier un employé existant */
    private void afficherFormulaireModification(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codeEmp = request.getParameter("codeEmp");
        Employe employe = employeDAO.findByCode(codeEmp);
        request.setAttribute("employe", employe);
        request.getRequestDispatcher("/WEB-INF/views/employe/form.jsp").forward(request, response);
    }

    /** Traite l'ajout d'un nouvel employé (soumission du formulaire) */
    private void inserer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Employe employe = new Employe(
                request.getParameter("codeEmp"),
                request.getParameter("nom"),
                request.getParameter("prenom"),
                request.getParameter("poste")
        );
        employeDAO.save(employe);
        response.sendRedirect("employes");
    }

    /** Traite la modification d'un employé existant */
    private void modifier(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Employe employe = new Employe(
                request.getParameter("codeEmp"),
                request.getParameter("nom"),
                request.getParameter("prenom"),
                request.getParameter("poste")
        );
        employeDAO.update(employe);
        response.sendRedirect("employes");
    }

    /** Supprime un employé à partir de son code */
    private void supprimer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String codeEmp = request.getParameter("codeEmp");
        employeDAO.delete(codeEmp);
        response.sendRedirect("employes");
    }

    /** Recherche des employés par code ou par nom (champ unique de recherche) */
    private void rechercher(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String motCle = request.getParameter("motCle");
        List<Employe> employes;
        if (motCle == null || motCle.trim().isEmpty()) {
            employes = employeDAO.findAll();
        } else {
            employes = employeDAO.rechercher(motCle.trim());
        }
        request.setAttribute("employes", employes);
        request.setAttribute("motCle", motCle);
        request.getRequestDispatcher("/WEB-INF/views/employe/liste.jsp").forward(request, response);
    }
}
