package org.example;

import org.example.Service.ProjetService;
import org.example.classes.Projet;
import org.example.classes.Tache;
import org.example.util.HibernateUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws ParseException {
        ProjetService projetService = new ProjetService();

        // 1️⃣ Créer un projet
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dateDebutProjet = sdf.parse("14/01/2013");
        Projet projet = new Projet();
        projet.setNom("Gestion de stock");
        projet.setDateDebut(dateDebutProjet);

        // 2️⃣ Créer les tâches
        Tache t1 = new Tache();
        t1.setNom("Analyse");
        t1.setDateDebutReelle(sdf.parse("10/02/2013"));
        t1.setDateFinReelle(sdf.parse("20/02/2013"));

        Tache t2 = new Tache();
        t2.setNom("Conception");
        t2.setDateDebutReelle(sdf.parse("10/03/2013"));
        t2.setDateFinReelle(sdf.parse("15/03/2013"));

        Tache t3 = new Tache();
        t3.setNom("Développement");
        t3.setDateDebutReelle(sdf.parse("10/04/2013"));
        t3.setDateFinReelle(sdf.parse("25/04/2013"));

        // 3️⃣ Lier les tâches au projet
        List<Tache> taches = new ArrayList<>();
        taches.add(t1);
        taches.add(t2);
        taches.add(t3);
        projet.setTaches(taches);

        // 4️⃣ Enregistrer le projet (et éventuellement les tâches si cascade activée)
        projetService.create(projet);

        // 5️⃣ Afficher le projet avec ses tâches
        projetService.afficherTachesProjet(projet);

        HibernateUtil.getSessionFactory().close();
    }
    }
