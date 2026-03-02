package ma.entreprise.entities;



import javax.persistence.*;
import java.util.Date;
import java.util.List;



@Entity
@Table(name = "contrat")
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Date dateDebut;
    private Date dateFin;
    private Long id;
    private StatutContrat statut;

   @ManyToOne
    private Contrat contrat;

    public Contrat (Date dateDebut, Date dateFin, StatutContrat statut) {

      this.dateDebut = dateDebut;
      this.dateFin = dateFin;
      this.statut = statut;


  }

    public Date getDateDebut() {
      return dateDebut;
  }

    public void setDateDebut(Date dateDebut) {
      this.dateDebut= dateDebut;
  }

    public Date getDateFin() {
      return dateFin;
  }

    public void setDateFin(Date dateFin) {
      this.dateFin= dateFin;
  }

    public StatutContrat getStatut() {
      return statut;
  }

    public void setStatut(StatutContrat statut) {
      this.statut= statut;
  }
}







