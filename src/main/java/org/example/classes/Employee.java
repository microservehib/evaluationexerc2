package org.example.classes;

import javax.persistence.*;
import java.util.List;
import java.util.stream.Collectors;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;

    @OneToMany(mappedBy = "employe")
    private List<Projet> Projets;


    @OneToMany(mappedBy = "employe")
    private List<EmployeTache> employeetache ;

    public Employee(String prenom, Long id, String nom, String telephone, List<Projet> projets, List<EmployeTache> employeetache) {
        this.prenom = prenom;
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
        Projets = projets;
        this.employeetache = employeetache;
    }

    public Employee() {

    }
// Getters, setters, constructeurs

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public List<Projet> getProjets() {
        return Projets;
    }

    public void setProjets(List<Projet> projets) {
        Projets = projets;
    }

    public List<EmployeTache> getEmployeetache() {
        return employeetache;
    }

    public void setEmployeetache(List<EmployeTache> employeetache) {
        this.employeetache = employeetache;
    }
    @OneToMany(mappedBy = "employe")
    private List<EmployeTache> employeTaches;

    public List<Tache> getAllTaches() {
        if (employeTaches == null) return List.of();
        return employeTaches.stream()
                .map(EmployeTache::getTache)
                .collect(Collectors.toList());
    }

}