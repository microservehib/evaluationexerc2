package org.example.classes;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Entity
public class EmployeTache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateDebutRelle;

    @Temporal(TemporalType.DATE)
    private Date dateFinRelle;

    @ManyToOne
    private Employee employe;

    @ManyToOne
    private Tache tache;

    // Constructors
    public EmployeTache(Date dateDebutRelle, Date dateFinRelle, Employee employe, Tache tache) {
        this.dateDebutRelle = dateDebutRelle;
        this.dateFinRelle = dateFinRelle;
        this.employe = employe;
        this.tache = tache;
    }

    public EmployeTache() {
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateDebutRelle() {
        return dateDebutRelle;
    }

    public void setDateDebutRelle(Date dateDebutRelle) {
        this.dateDebutRelle = dateDebutRelle;
    }

    public Date getDateFinRelle() {
        return dateFinRelle;
    }

    public void setDateFinRelle(Date dateFinRelle) {
        this.dateFinRelle = dateFinRelle;
    }

    public Employee getEmploye() {
        return employe;
    }

    public void setEmploye(Employee employe) {
        this.employe = employe;
    }

    public Tache getTache() {
        return tache;
    }

    public void setTache(Tache tache) {
        this.tache = tache;
    }

    // Convenience method to get formatted date as String
    public String getDateDebut() {
        if (dateDebutRelle == null) return "";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(dateDebutRelle);
    }

    public String getDateFin() {
        if (dateFinRelle == null) return "";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(dateFinRelle);
    }


}
