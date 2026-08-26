package gestionaffectations.dao;

import gestionaffectations.model.Lieu;
import gestionaffectations.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class LieuDAO {

    /** CREATE */
    public void save(Lieu lieu) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(lieu);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** UPDATE */
    public void update(Lieu lieu) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(lieu);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** DELETE */
    public void delete(String codeLieu) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Lieu lieu = session.get(Lieu.class, codeLieu);
            if (lieu != null) {
                session.delete(lieu);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    /** READ : par code (clé primaire) */
    public Lieu findByCode(String codeLieu) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Lieu.class, codeLieu);
        }
    }

    /** READ : liste tous les lieux */
    public List<Lieu> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Lieu> query = session.createQuery("from Lieu order by designation", Lieu.class);
            return query.list();
        }
    }
}
