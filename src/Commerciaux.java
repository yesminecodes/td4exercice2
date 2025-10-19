public class Commerciaux extends Employe {
    private int chiffre;
    private double somme;
    public Commerciaux(String nom) {
        super(nom);
    }
    public Commerciaux(String nom,double somme,int chiffre) {
        super(nom);
        this.chiffre = chiffre;
        this.somme = somme;
    }
    public void setInfosSalire(double somme,int chiffre) {
        this.somme = somme;
        this.chiffre = chiffre;
    }
    public double calculSalaire() {
        double salaire = 0;
        double a = chiffre * 0.1;
        salaire = somme+a;
        return salaire;
    }
}
