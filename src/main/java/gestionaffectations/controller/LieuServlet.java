package gestionaffectations.controller;

import gestionaffectations.dao.LieuDAO;
import gestionaffectations.model.Lieu;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Contrôleur pour l'entité Lieu : liste, ajout, modification, suppression.
 * URL de base : /lieux
 */
@WebServlet("/lieux")
public class LieuServlet extends HttpServlet {

    private final LieuDAO lieuDAO = new LieuDAO();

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

        if ("insert".equals(action)) {
            inserer(request, response);
        } else if ("update".equals(action)) {
            modifier(request, response);
        } else {
            lister(request, response);
        }
    }

    private void lister(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Lieu> lieux = lieuDAO.findAll();
        request.setAttribute("lieux", lieux);
        request.getRequestDispatcher("/WEB-INF/views/lieu/liste.jsp").forward(request, response);
    }

    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/lieu/form.jsp").forward(request, response);
    }

    private void afficherFormulaireModification(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codeLieu = request.getParameter("codeLieu");
        Lieu lieu = lieuDAO.findByCode(codeLieu);
        request.setAttribute("lieu", lieu);
        request.getRequestDispatcher("/WEB-INF/views/lieu/form.jsp").forward(request, response);
    }

    private void inserer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Lieu lieu = new Lieu(
                request.getParameter("codeLieu"),
                request.getParameter("designation"),
                request.getParameter("province")
        );
        lieuDAO.save(lieu);
        response.sendRedirect("lieux");
    }

    private void modifier(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Lieu lieu = new Lieu(
                request.getParameter("codeLieu"),
                request.getParameter("designation"),
                request.getParameter("province")
        );
        lieuDAO.update(lieu);
        response.sendRedirect("lieux");
    }

    private void supprimer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String codeLieu = request.getParameter("codeLieu");
        lieuDAO.delete(codeLieu);
        response.sendRedirect("lieux");
    }
}
