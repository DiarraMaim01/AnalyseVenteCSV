package data;

public class ventes {
    private String produit;
    private int quantite;
    private double prixUnitaire;

   public ventes(String produit, int quantite, double prixUnitaire) {
       this.produit = produit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
   }

    public String getProduit() {
       return produit;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public double total() { return quantite * prixUnitaire; }

    @Override
    public String toString() {
        return "ventes{" +
                "produit='" + produit + '\'' +
                ", quantite=" + quantite +
                ", prixUnitaire=" + prixUnitaire +
                '}';
    }
}
