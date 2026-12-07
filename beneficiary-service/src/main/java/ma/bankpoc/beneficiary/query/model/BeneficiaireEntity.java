package ma.bankpoc.beneficiary.query.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import ma.bankpoc.beneficiary.domain.TypePersonne;

@Entity
@Table(name = "beneficiaires")
public class BeneficiaireEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false, length = 24)
    private String rib;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypePersonne typePersonne;

    protected BeneficiaireEntity() {
    }

    public BeneficiaireEntity(String id, String nom, String prenom, String rib, TypePersonne typePersonne) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.rib = rib;
        this.typePersonne = typePersonne;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getRib() { return rib; }
    public void setRib(String rib) { this.rib = rib; }
    public TypePersonne getTypePersonne() { return typePersonne; }
    public void setTypePersonne(TypePersonne typePersonne) { this.typePersonne = typePersonne; }
}
