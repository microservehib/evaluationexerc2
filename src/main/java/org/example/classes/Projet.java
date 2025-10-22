package org.example.classes;
import javax.persistence.*;
import java.util.Date;
import java.util.List;
@Entity
public class Projet {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String nom;
        @Temporal(TemporalType.DATE)
        private Date dateDebut;

        @OneToMany(mappedBy = "Project", cascade = CascadeType.ALL)
         private List<Tache> taches;
        @ManyToOne
        private Employee employe;

    public Projet(Employee employe, List<Tache> taches, Date dateDebut, String nom, Long id) {
        this.employe = employe;
        this.taches = taches;
        this.dateDebut = dateDebut;
        this.nom = nom;
        this.id = id;
    }

    public Projet() {

    }

    // Getters, setters, constructeurs

    public Employee getEmploye() {
        return employe;
    }

    public void setEmploye(Employee employe) {
        this.employe = employe;
    }

    public List<Tache> getTaches() {
        return taches;
    }

    public void setTaches(List<Tache> taches) {
        this.taches = taches;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
