package org.example.Service;

import org.example.classes.Projet;
import org.example.classes.Tache;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.text.SimpleDateFormat;
import java.util.List;

public class ProjetService implements IDao<Projet> {

    @Override
    public boolean create(Projet o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Projet o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Projet o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public Projet getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Projet p = session.get(Projet.class, id);
        session.close();
        return p;
    }

    @Override
    public List<Projet> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> list = session.createQuery("from Projet", Projet.class).list();
        session.close();
        return list;
    }

    // Afficher les tâches planifiées pour un projet
    public void afficherTachesPlanifiees(Projet projet) {
        System.out.println("Projet : " + projet.getId() + "      Nom : " + projet.getNom() +
                "     Date début : " + projet.getDateDebut());
        System.out.println("Liste des tâches:");
        System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");
        projet.getTaches().forEach(t -> System.out.println(
                t.getId() + "  " + t.getNom() + "  " + t.getDateDebutReelle() + "  " + t.getDateFinReelle()
        ));
    }
    public void afficherTachesProjet(Projet projet) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Projet : " + projet.getId() +
                "      Nom : " + projet.getNom() +
                "     Date début : " + (projet.getDateDebut() != null ? sdf.format(projet.getDateDebut()) : ""));

        System.out.println("Liste des tâches:");
        System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");

        if (projet.getTaches() != null) {
            for (Tache t : projet.getTaches()) {
                String debut = t.getDateDebutReelle() != null ? sdf.format(t.getDateDebutReelle()) : "";
                String fin = t.getDateFinReelle() != null ? sdf.format(t.getDateFinReelle()) : "";
                System.out.println(t.getId() + "  " + t.getNom() + "  " + debut + "  " + fin);
            }
        }
    }
}