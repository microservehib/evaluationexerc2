package org.example.Service;

import org.example.classes.Employee;
import org.example.classes.Projet;
import org.example.classes.Tache;
import org.example.classes.EmployeTache;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService implements IDao<Employee> {

    @Override
    public boolean create(Employee e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(e);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(Employee e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(e);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean delete(Employee e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(e);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public Employee getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee e = session.get(Employee.class, id);
        session.close();
        return e;
    }

    @Override
    public List<Employee> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list = session.createQuery("from Employee", Employee.class).list();
        session.close();
        return list;
    }

    // Custom Methods

    // List all projects managed by an employee
    public List<Projet> getProjectsByEmployee(Employee e) {
        if (e.getProjets() == null) return List.of();
        return e.getProjets();
    }

    // List all tasks assigned to an employee
    public List<Tache> getTasksByEmployee(Employee e) {
        if (e.getEmployeetache() == null) return List.of();
        return e.getEmployeetache().stream()
                .map(EmployeTache::getTache)
                .collect(Collectors.toList());
    }

    // Display tasks with real dates
    public void afficherTachesReelles(Employee e) {
        System.out.println("Employee: " + e.getNom() + " " + e.getPrenom());
        System.out.println("Liste des tâches réalisées:");
        System.out.println("Num  Nom           Date Début Réelle   Date Fin Réelle");

        getTasksByEmployee(e).forEach(t -> {
            EmployeTache et = t.getEmployeTaches().stream()
                    .filter(rel -> rel.getEmploye().equals(e))
                    .findFirst()
                    .orElse(null);
            if (et != null) {
                System.out.println(
                        t.getId() + "  " +
                                t.getNom() + "  " +
                                et.getDateDebut() + "  " +
                                et.getDateFin()
                );
            }
        });
    }
}
