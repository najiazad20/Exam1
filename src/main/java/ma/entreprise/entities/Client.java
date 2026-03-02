package ma.entreprise.entities;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "client")


public class Client{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String nom;
    private String prenom;
    private Long id;
    private String cin;
    private String email;
    private String telephone;

    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER)
    private List<Contrat> Contats;

    public Client(Long id) {
        this.id = id;
    }

    public Client(String nom, String prenom, Long id, String email, String cin, String telephone) {

        this.nom = nom;
        this.prenom = prenom;
        this.id = id;
        this.email=email;
        this.telephone=telephone;
        this.cin=cin;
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

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }




}

