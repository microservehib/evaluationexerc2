package org.example.Service;

import org.example.classes.Tache;
import org.example.util.HibernateUtil;
import org.example.dao.IDao;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class TacheService implements IDao<Tache> {

    @Override
    public boolean create(Tache tache) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(tache);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Tache tache) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(tache);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Tache tache) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(tache);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public Tache getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Tache tache = session.get(Tache.class, id);
        session.close();
        return tache;
    }

    @Override
    public List<Tache> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> list = session.createQuery("from Tache", Tache.class).list();
        session.close();
        return list;
    }

    // Custom Methods

    // List tasks with price greater than 1000 DH using NamedQuery
    public List<Tache> getTachesPrixSup1000() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createNamedQuery("Tache.prixSup1000", Tache.class).getResultList();
        session.close();
        return taches;
    }

    // List tasks realized between two dates using NamedQuery
    public List<Tache> getTachesEntreDates(Date start, Date end) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createNamedQuery("Tache.realiseEntreDates", Tache.class)
                .setParameter("start", start)
                .setParameter("end", end)
                .getResultList();
        session.close();
        return taches;
    }

    // Optional: display tasks with details
    public void afficherTaches(List<Tache> taches) {
        System.out.println("Num  Nom          Prix   Date Début Réelle   Date Fin Réelle");
        for (Tache t : taches) {
            System.out.println(
                    t.getId() + "  " +
                            t.getNom() + "  " +
                            t.getPrix() + " DH  " +
                            (t.getDateDebutReelle() != null ? t.getDateDebutReelle() : "") + "  " +
                            (t.getDateFinReelle() != null ? t.getDateFinReelle() : "")
            );
        }
    }
}
