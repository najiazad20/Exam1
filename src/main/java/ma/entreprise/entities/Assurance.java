package ma.entreprise.entities;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import java.util.List;


@Entity
public class Assurance{
    private double montant;
    private String type;
    private Long id;
    private String couverture;

    @OneToMany(mappedBy = "assurance", fetch = FetchType.EAGER)
    private List<Contrat> contrats;
    public Assurance(List<Contrat> contrats) {
        this.contrats = contrats;
    }

    public Assurance (String couverture, String type, double montant, List<Assurance> assurances) {

        this.montant = montant;
        this.couverture = couverture;
        this.type=type;

        this.contrats = contrats;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type= type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant= montant;
    }

    public String getCouverture() {
        return couverture;
    }

    public void setCouverture(String couverture) {
        this.couverture= couverture;
    }





}

