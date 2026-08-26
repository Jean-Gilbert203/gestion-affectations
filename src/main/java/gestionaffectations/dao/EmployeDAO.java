package gestionaffectations.dao;

import gestionaffectations.model.Employe;
import gestionaffectations.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeDAO {

    /** CREATE : ajoute un nouvel employé */
    public void save(Employe employe) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(employe);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** UPDATE : met à jour un employé existant */
    public void update(Employe employe) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(employe);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** DELETE : supprime un employé à partir de son code */
    public void delete(String codeEmp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employe employe = session.get(Employe.class, codeEmp);
            if (employe != null) {
                session.delete(employe);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** READ : récupère un employé par son code (clé primaire) */
    public Employe findByCode(String codeEmp) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employe.class, codeEmp);
        }
    }

    /** READ : liste tous les employés */
    public List<Employe> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employe> query = session.createQuery("from Employe order by nom", Employe.class);
            return query.list();
        }
    }

    /**
     * RECHERCHE : recherche des employés par nom (recherche partielle, insensible à la casse).
     * Utilisé pour le traitement "Recherche des employés par son code ou son nom".
     */
    public List<Employe> findByNom(String nom) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employe> query = session.createQuery(
                    "from Employe e where lower(e.nom) like :nom or lower(e.prenom) like :nom",
                    Employe.class);
            query.setParameter("nom", "%" + nom.toLowerCase() + "%");
            return query.list();
        }
    }

    /**
     * RECHERCHE combinée : recherche par code exact OU par nom/prénom partiel.
     * Pratique pour un unique champ de recherche côté JSP.
     */
    public List<Employe> rechercher(String motCle) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employe> query = session.createQuery(
                    "from Employe e where lower(e.codeEmp) = :mc " +
                    "or lower(e.nom) like :like or lower(e.prenom) like :like",
                    Employe.class);
            query.setParameter("mc", motCle.toLowerCase());
            query.setParameter("like", "%" + motCle.toLowerCase() + "%");
            return query.list();
        }
    }
}
