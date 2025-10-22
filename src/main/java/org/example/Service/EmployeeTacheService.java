package org.example.Service;

import org.example.classes.EmployeTache;
import org.example.classes.Projet;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeeTacheService  implements IDao<EmployeTache> {

    @Override
    public boolean create(EmployeTache o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(EmployeTache o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(EmployeTache o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public EmployeTache getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        EmployeTache p = session.get(EmployeTache.class, id);
        session.close();
        return p;
    }

    @Override
    public List<EmployeTache> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> list = session.createQuery("from EmployeTache", EmployeTache.class).list();
        session.close();
        return list;
    }

    // Afficher les tâches planifiées pour un projet
    public void afficherTachesPlanifiees(Projet projet) {
        System.out.println("Projet : " + projet.getId() + "      Nom : " + projet.getNom() +
                "     Date début : " + projet.getDateDebut());
        System.out.println("Liste des tâches:");
        System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");

        projet.getTaches().forEach(t -> {
            t.getEmployeTaches().forEach(et -> {
                System.out.println(
                        t.getId() + "  " + t.getNom() + "  " +
                                (et.getDateDebutRelle() != null ? et.getDateDebut() : "N/A") + "  " +
                                (et.getDateFinRelle() != null ? et.getDateFin() : "N/A")
                );
            });
        });
    }

}