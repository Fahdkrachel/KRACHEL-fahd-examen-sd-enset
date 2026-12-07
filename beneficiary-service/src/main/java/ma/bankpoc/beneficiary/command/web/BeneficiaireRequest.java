package ma.bankpoc.beneficiary.command.web;

import io.swagger.v3.oas.annotations.media.Schema;
import ma.bankpoc.beneficiary.domain.TypePersonne;

@Schema(description = "Informations complètes d'un bénéficiaire")
public class BeneficiaireRequest {
    @Schema(description = "Nom", example = "El Amrani")
    private String nom;

    @Schema(description = "Prénom", example = "Sara")
    private String prenom;

    @Schema(description = "RIB de 24 chiffres; le dernier chiffre est la somme des 23 premiers modulo 10",
            example = "123456789012345678901236")
    private String rib;

    @Schema(description = "Type de personne", example = "PHYSIQUE", requiredMode = Schema.RequiredMode.REQUIRED)
    private TypePersonne typePersonne;

    public BeneficiaireRequest() {
    }

    public BeneficiaireRequest(String nom, String prenom, String rib, TypePersonne typePersonne) {
        this.nom = nom;
        this.prenom = prenom;
        this.rib = rib;
        this.typePersonne = typePersonne;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getRib() { return rib; }
    public void setRib(String rib) { this.rib = rib; }
    public TypePersonne getTypePersonne() { return typePersonne; }
    public void setTypePersonne(TypePersonne typePersonne) { this.typePersonne = typePersonne; }
}
