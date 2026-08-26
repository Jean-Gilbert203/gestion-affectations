package gestionaffectations.dao;

import gestionaffectations.model.Affecter;
import gestionaffectations.model.AffecterId;
import gestionaffectations.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AffecterDAO {

    /** CREATE : ajoute une nouvelle affectation */
    public void save(Affecter affecter) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(affecter);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** UPDATE : met à jour une affectation existante (ex. changement de date) */
    public void update(Affecter affecter) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(affecter);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** DELETE : supprime une affectation à partir de sa clé composite */
    public void delete(String codeEmp, String codeLieu) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            AffecterId id = new AffecterId(codeEmp, codeLieu);
            Affecter affecter = session.get(Affecter.class, id);
            if (affecter != null) {
                session.delete(affecter);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** READ : récupère une affectation par sa clé composite */
    public Affecter findById(String codeEmp, String codeLieu) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Affecter.class, new AffecterId(codeEmp, codeLieu));
        }
    }

    /**
     * READ : liste toutes les affectations.
     * "join fetch" force Hibernate à charger employe et lieu immédiatement
     * (pendant que la Session est encore ouverte), au lieu d'attendre un accès
     * différé qui échouerait une fois la Session fermée (LazyInitializationException).
     */
    public List<Affecter> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Affecter> query = session.createQuery(
                    "select a from Affecter a " +
                    "join fetch a.employe " +
                    "join fetch a.lieu " +
                    "order by a.date desc",
                    Affecter.class);
            return query.list();
        }
    }

    /** READ : toutes les affectations d'un employé donné */
    public List<Affecter> findByEmploye(String codeEmp) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Affecter> query = session.createQuery(
                    "select a from Affecter a " +
                    "join fetch a.employe " +
                    "join fetch a.lieu " +
                    "where a.employe.codeEmp = :codeEmp", Affecter.class);
            query.setParameter("codeEmp", codeEmp);
            return query.list();
        }
    }

    /** READ : toutes les affectations pour un lieu donné */
    public List<Affecter> findByLieu(String codeLieu) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Affecter> query = session.createQuery(
                    "select a from Affecter a " +
                    "join fetch a.employe " +
                    "join fetch a.lieu " +
                    "where a.lieu.codeLieu = :codeLieu", Affecter.class);
            query.setParameter("codeLieu", codeLieu);
            return query.list();
        }
    }
}
