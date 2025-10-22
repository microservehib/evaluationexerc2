package org.example.classes;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name="Tache.prixSup1000", query="from Tache t where t.prix > 1000"),
        @NamedQuery(name="Tache.realiseEntreDates", query="from Tache t where t.dateDebutReelle >= :start and t.dateFinReelle <= :end")
})
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private Double prix;

    @Temporal(TemporalType.DATE)
    private Date dateDebutReelle;

    @Temporal(TemporalType.DATE)
    private Date dateFinReelle;

    @ManyToOne
    private Projet Project;

    @OneToMany(mappedBy = "tache")
    private List<EmployeTache> employeTaches; // renamed for clarity

    // Constructors
    public Tache(String nom, Long id, Double prix, Date dateDebutReelle, Date dateFinReelle, Projet project, List<EmployeTache> employeTaches) {
        this.nom = nom;
        this.id = id;
        this.prix = prix;
        this.dateDebutReelle = dateDebutReelle;
        this.dateFinReelle = dateFinReelle;
        this.Project = project;
        this.employeTaches = employeTaches;
    }

    public Tache() {}

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Double getPrix() { return prix; }
    public void setPrix(Double prix) { this.prix = prix; }

    public Date getDateDebutReelle() { return dateDebutReelle; }
    public void setDateDebutReelle(Date dateDebutReelle) { this.dateDebutReelle = dateDebutReelle; }

    public Date getDateFinReelle() { return dateFinReelle; }
    public void setDateFinReelle(Date dateFinReelle) { this.dateFinReelle = dateFinReelle; }

    public Projet getProject() { return Project; }
    public void setProject(Projet project) { this.Project = project; }

    public List<EmployeTache> getEmployeTaches() {
        return employeTaches; // simply return the list of employee-task relations
    }

    public void setEmployeTaches(List<EmployeTache> employeTaches) {
        this.employeTaches = employeTaches;
    }
}
