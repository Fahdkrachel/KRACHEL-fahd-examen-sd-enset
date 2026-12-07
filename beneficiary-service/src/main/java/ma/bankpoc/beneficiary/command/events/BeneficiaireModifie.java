package ma.bankpoc.beneficiary.command.events;

import ma.bankpoc.beneficiary.domain.TypePersonne;
import java.util.Objects;

public class BeneficiaireModifie {
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;

    public BeneficiaireModifie() {
    }

    public BeneficiaireModifie(String id, String nom, String prenom, String rib, TypePersonne typePersonne) {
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

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof BeneficiaireModifie that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(nom, that.nom)
                && Objects.equals(prenom, that.prenom) && Objects.equals(rib, that.rib)
                && typePersonne == that.typePersonne;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom, prenom, rib, typePersonne);
    }
}
